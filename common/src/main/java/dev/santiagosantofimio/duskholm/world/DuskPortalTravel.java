package dev.santiagosantofimio.duskholm.world;

import dev.santiagosantofimio.duskholm.block.DuskPortalBlock;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import java.util.Optional;
import java.util.OptionalInt;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.block.state.BlockState;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

public final class DuskPortalTravel {

	private static final int SEARCH_STEP = 4;
	private static final int FALLBACK_DUSKHOLM_Y = 110;
	private static final int DUSKHOLM_TOP = 180;
	private static final int DUSKHOLM_BOTTOM = 14;

	private DuskPortalTravel() {
	}

	private static final Map<UUID, long[]> WAITING = new ConcurrentHashMap<>();

	public record Exit(ServerLevel level, Vec3 position, float yRot, float xRot) {
	}

	public static void touch(ServerLevel level, ServerPlayer player) {
		long now = level.getGameTime();
		long[] state = WAITING.compute(player.getUUID(), (id, previous) ->
				previous == null || now - previous[1] > 2 ? new long[] {now, now} : new long[] {previous[0], now});
		int required = player.getAbilities().invulnerable ? 1 : DuskholmConfig.get().portalTransitionTicks();
		if (now - state[0] < required) {
			return;
		}
		WAITING.remove(player.getUUID());
		Exit exit = destination(level, player);
		if (exit != null) {
			player.teleportTo(exit.level(), exit.position().x, exit.position().y, exit.position().z, exit.yRot(), exit.xRot());
		}
	}

	public static Exit destination(ServerLevel source, Entity entity) {
		ServerLevel target = source.getServer().getLevel(DuskholmDimensions.counterpart(source.dimension()));
		if (target == null) {
			return null;
		}
		return travelTo(target, target.dimension().equals(DuskholmDimensions.DUSKHOLM), entity);
	}

	public static Exit travelTo(ServerLevel target, boolean scanColumn, Entity entity) {
		Vec3 exit = resolveExit(target, scanColumn, entity.blockPosition());
		return new Exit(target, exit, entity.getYRot(), entity.getXRot());
	}

	private static Vec3 resolveExit(ServerLevel target, boolean scanColumn, BlockPos origin) {
		Optional<BlockPos> existing = findExisting(target, origin);
		if (existing.isPresent()) {
			return exitBesidePortal(target, existing.get());
		}
		DestinationSearch.Spot spot = DestinationSearch
				.find(new LevelProbe(target, scanColumn), origin.getX(), origin.getZ(), DuskholmConfig.get().portalSearchRadius(), SEARCH_STEP)
				.orElseGet(() -> fallbackSpot(target, scanColumn, origin));
		buildPortal(target, spot);
		return new Vec3(spot.x() + 1.0, spot.y(), spot.z() + 1.5);
	}

	private static Optional<BlockPos> findExisting(ServerLevel level, BlockPos origin) {
		BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
		BlockPos best = null;
		double bestDistance = Double.MAX_VALUE;
		for (int dx = -DuskholmConfig.get().portalLookupRadius(); dx <= DuskholmConfig.get().portalLookupRadius(); dx++) {
			for (int dz = -DuskholmConfig.get().portalLookupRadius(); dz <= DuskholmConfig.get().portalLookupRadius(); dz++) {
				int x = origin.getX() + dx;
				int z = origin.getZ() + dz;
				if (!level.getWorldBorder().isWithinBounds(x, z)) {
					continue;
				}
				for (int y = level.getMinBuildHeight(); y < level.getMaxBuildHeight(); y++) {
					cursor.set(x, y, z);
					if (level.getBlockState(cursor).is(ModBlocks.DUSK_PORTAL.get())) {
						double distance = dx * dx + dz * dz;
						if (distance < bestDistance) {
							bestDistance = distance;
							best = cursor.immutable();
						}
						break;
					}
				}
			}
		}
		return Optional.ofNullable(best);
	}

	private static Vec3 exitBesidePortal(ServerLevel level, BlockPos portalPos) {
		BlockPos bottom = portalPos;
		while (level.getBlockState(bottom.below()).is(ModBlocks.DUSK_PORTAL.get())) {
			bottom = bottom.below();
		}
		Direction.Axis axis = level.getBlockState(bottom).getValue(DuskPortalBlock.AXIS);
		Direction side = axis == Direction.Axis.X ? Direction.SOUTH : Direction.EAST;
		for (Direction candidate : new Direction[] {side, side.getOpposite()}) {
			BlockPos out = bottom.relative(candidate);
			if (isStandable(level, out)) {
				return Vec3.atBottomCenterOf(out);
			}
		}
		BlockPos out = bottom.relative(side);
		clearStandingSpace(level, out);
		return Vec3.atBottomCenterOf(out);
	}

	private static void clearStandingSpace(ServerLevel level, BlockPos pos) {
		BlockPos floor = pos.below();
		if (!level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP)
				|| !level.getBlockState(floor).getFluidState().isEmpty()) {
			level.setBlock(floor, ModBlocks.PORTAL_FRAME.get().defaultBlockState(), 3);
		}
		for (BlockPos cell : new BlockPos[] {pos, pos.above()}) {
			if (!level.getBlockState(cell).isAir()) {
				level.setBlock(cell, Blocks.AIR.defaultBlockState(), 3);
			}
		}
	}

	private static boolean isStandable(ServerLevel level, BlockPos pos) {
		BlockState feet = level.getBlockState(pos);
		BlockState head = level.getBlockState(pos.above());
		BlockState floor = level.getBlockState(pos.below());
		return feet.isAir() && head.isAir() && floor.isFaceSturdy(level, pos.below(), Direction.UP)
				&& floor.getFluidState().isEmpty();
	}

	private static DestinationSearch.Spot fallbackSpot(ServerLevel level, boolean scanColumn, BlockPos origin) {
		int y = scanColumn
				? FALLBACK_DUSKHOLM_Y
				: level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, origin.getX(), origin.getZ());
		y = Math.max(level.getMinBuildHeight() + 2, Math.min(y, level.getMaxBuildHeight() - 6));
		return new DestinationSearch.Spot(origin.getX(), y, origin.getZ());
	}

	private static void buildPortal(ServerLevel level, DestinationSearch.Spot spot) {
		BlockState frame = ModBlocks.PORTAL_FRAME.get().defaultBlockState();
		BlockState portal = ModBlocks.DUSK_PORTAL.get().defaultBlockState()
				.setValue(DuskPortalBlock.AXIS, Direction.Axis.X);
		BlockState air = Blocks.AIR.defaultBlockState();
		int x0 = spot.x();
		int y0 = spot.y();
		int z0 = spot.z();
		for (int x = x0 - 1; x <= x0 + 2; x++) {
			for (int z = z0 - 1; z <= z0 + 1; z++) {
				BlockPos floor = new BlockPos(x, y0 - 1, z);
				if (z == z0 || !level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP)) {
					level.setBlock(floor, frame, 3);
				}
				for (int y = y0; y <= y0 + 3; y++) {
					if (z != z0) {
						level.setBlock(new BlockPos(x, y, z), air, 3);
					}
				}
			}
		}
		for (int y = y0; y <= y0 + 3; y++) {
			for (int x = x0 - 1; x <= x0 + 2; x++) {
				boolean border = x == x0 - 1 || x == x0 + 2 || y == y0 + 3;
				level.setBlock(new BlockPos(x, y, z0), border ? frame : portal, 3);
			}
		}
	}

	private static final class LevelProbe implements DestinationSearch.Probe {

		private final ServerLevel level;
		private final boolean scanColumn;

		private LevelProbe(ServerLevel level, boolean scanColumn) {
			this.level = level;
			this.scanColumn = scanColumn;
		}

		@Override
		public OptionalInt floorY(int x, int z) {
			if (!level.getWorldBorder().isWithinBounds(x, z)) {
				return OptionalInt.empty();
			}
			if (!scanColumn) {
				int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
				return y > level.getMinBuildHeight() ? OptionalInt.of(y) : OptionalInt.empty();
			}
			BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
			for (int y = DUSKHOLM_TOP; y >= DUSKHOLM_BOTTOM; y--) {
				cursor.set(x, y - 1, z);
				BlockState floor = level.getBlockState(cursor);
				if (!floor.isAir()) {
					return floor.getFluidState().isEmpty() ? OptionalInt.of(y) : OptionalInt.empty();
				}
			}
			return OptionalInt.empty();
		}

		@Override
		public boolean isSafe(int x, int y, int z) {
			if (y + 4 >= level.getMaxBuildHeight() || y - 1 <= level.getMinBuildHeight()) {
				return false;
			}
			BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
			for (int ix = x - 1; ix <= x + 2; ix++) {
				for (int iz = z - 1; iz <= z + 1; iz++) {
					if (!level.getWorldBorder().isWithinBounds(ix, iz)) {
						return false;
					}
					for (int iy = y - 1; iy <= y + 3; iy++) {
						cursor.set(ix, iy, iz);
						if (!level.getBlockState(cursor).getFluidState().isEmpty()) {
							return false;
						}
					}
				}
			}
			cursor.set(x, y - 1, z);
			return level.getBlockState(cursor).isFaceSturdy(level, cursor, Direction.UP);
		}
	}
}
