package dev.santiagosantofimio.duskholm.world;

import dev.santiagosantofimio.duskholm.registry.ModSounds;
import dev.santiagosantofimio.duskholm.block.StarAltarBlock;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

public final class AltarTravel {
	private static final int SEARCH_STEP = 4;
	private static final int FALLBACK_DUSKHOLM_Y = 110;
	private static final int DUSKHOLM_TOP = 180;
	private static final int DUSKHOLM_BOTTOM = GeyserLaunch.ISLANDS_BOTTOM;
	private static final int FOOTPRINT = 4;
	private static final int HEIGHT = 6;
	private static final int NIGHT_START = 13000;
	private static final int NIGHT_END = 23000;
	private static final long GAP_RESET_TICKS = 12;
	private static final long MESSAGE_INTERVAL_TICKS = 60;
	private static final Map<UUID, long[]> WAITING = new ConcurrentHashMap<>();

	private AltarTravel() {
	}

	public static boolean isNight(Level level) {
		long time = level.getDayTime() % 24000L;
		return time >= NIGHT_START && time < NIGHT_END;
	}

	public static String blocker(ServerLevel level, BlockPos altar) {
		if (level.dimension().equals(DuskholmDimensions.DUSKHOLM)) {
			return null;
		}
		if (!level.dimension().equals(Level.OVERWORLD)) {
			return "message.duskholm.altar_wrong_dimension";
		}
		if (!StarAltarBlock.isRingComplete(level, altar)) {
			return "message.duskholm.altar_needs_pillars";
		}
		if (!isNight(level)) {
			return "message.duskholm.altar_needs_night";
		}
		if (!level.canSeeSky(altar.above())) {
			return "message.duskholm.altar_needs_sky";
		}
		return null;
	}

	public static void touch(ServerLevel level, BlockPos altar, ServerPlayer player) {
		long now = level.getGameTime();
		long[] state = WAITING.compute(player.getUUID(), (id, previous) -> previous == null || now - previous[1] > GAP_RESET_TICKS
				? new long[] {now, now, Long.MIN_VALUE}
				: new long[] {previous[0], now, previous[2]});
		String blocked = blocker(level, altar);
		if (blocked != null) {
			if (now - state[2] >= MESSAGE_INTERVAL_TICKS) {
				state[2] = now;
				player.displayClientMessage(Component.translatable(blocked), true);
			}
			state[0] = now;
			return;
		}
		level.sendParticles(ParticleTypes.END_ROD, altar.getX() + 0.5, altar.getY() + 1.0, altar.getZ() + 0.5, 6, 0.3, 0.8,
				0.3, 0.05);
		int required = player.getAbilities().invulnerable ? 1 : DuskholmConfig.get().portalTransitionTicks();
		if (now - state[0] < required) {
			return;
		}
		WAITING.remove(player.getUUID());
		DimensionTransition transition = destination(level, player);
		if (transition == null) {
			return;
		}
		if (level.dimension().equals(Level.OVERWORLD)) {
			StarAltarBlock.setRingCharge(level, altar, false);
		}
		level.playSound(null, altar, ModSounds.ALTAR_TRAVEL.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
		player.changeDimension(transition);
	}

	public static DimensionTransition destination(ServerLevel source, Entity entity) {
		ServerLevel target = source.getServer().getLevel(DuskholmDimensions.counterpart(source.dimension()));
		if (target == null) {
			return null;
		}
		return travelTo(target, target.dimension().equals(DuskholmDimensions.DUSKHOLM), entity);
	}

	public static DimensionTransition travelTo(ServerLevel target, boolean scanColumn, Entity entity) {
		Vec3 exit = resolveExit(target, scanColumn, entity.blockPosition());
		return new DimensionTransition(target, exit, Vec3.ZERO, entity.getYRot(), entity.getXRot(),
				DimensionTransition.DO_NOTHING);
	}

	private static Vec3 resolveExit(ServerLevel target, boolean scanColumn, BlockPos origin) {
		Optional<BlockPos> existing = findExisting(target, origin);
		if (existing.isPresent()) {
			return exitBesideAltar(target, existing.get());
		}
		DestinationSearch.Spot spot = DestinationSearch
				.find(new LevelProbe(target, scanColumn), origin.getX(), origin.getZ(), DuskholmConfig.get().portalSearchRadius(), SEARCH_STEP)
				.orElseGet(() -> fallbackSpot(target, scanColumn, origin));
		buildAltar(target, spot, scanColumn);
		return Vec3.atBottomCenterOf(new BlockPos(spot.x() + 2, spot.y(), spot.z()));
	}

	private static Optional<BlockPos> findExisting(ServerLevel level, BlockPos origin) {
		BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
		BlockPos best = null;
		double bestDistance = Double.MAX_VALUE;
		int radius = Math.max(DuskholmConfig.get().portalLookupRadius(), DuskholmConfig.get().portalSearchRadius());
		for (int dx = -radius; dx <= radius; dx++) {
			for (int dz = -radius; dz <= radius; dz++) {
				int x = origin.getX() + dx;
				int z = origin.getZ() + dz;
				if (!level.getWorldBorder().isWithinBounds(x, z)) {
					continue;
				}
				for (int y = level.getMinBuildHeight(); y < level.getMaxBuildHeight(); y++) {
					cursor.set(x, y, z);
					if (level.getBlockState(cursor).is(ModBlocks.STAR_ALTAR.get())) {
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

	private static Vec3 exitBesideAltar(ServerLevel level, BlockPos altar) {
		for (Direction side : new Direction[] {Direction.EAST, Direction.WEST, Direction.SOUTH, Direction.NORTH}) {
			BlockPos out = altar.relative(side, 2);
			if (isStandable(level, out)) {
				return Vec3.atBottomCenterOf(out);
			}
		}
		BlockPos out = altar.relative(Direction.EAST, 2);
		clearStandingSpace(level, out);
		return Vec3.atBottomCenterOf(out);
	}

	private static void clearStandingSpace(ServerLevel level, BlockPos pos) {
		BlockPos floor = pos.below();
		if (!level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP)
				|| !level.getBlockState(floor).getFluidState().isEmpty()) {
			level.setBlock(floor, ModBlocks.DUSK_STONE.get().defaultBlockState(), 3);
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
		y = Math.max(level.getMinBuildHeight() + 2, Math.min(y, level.getMaxBuildHeight() - HEIGHT - 2));
		return new DestinationSearch.Spot(origin.getX(), y, origin.getZ());
	}

	public static void buildAltar(ServerLevel level, DestinationSearch.Spot spot, boolean charged) {
		BlockState platform = charged
				? ModBlocks.DUSK_STONE.get().defaultBlockState()
				: Blocks.STONE_BRICKS.defaultBlockState();
		BlockState air = Blocks.AIR.defaultBlockState();
		for (int dx = -FOOTPRINT; dx <= FOOTPRINT; dx++) {
			for (int dz = -FOOTPRINT; dz <= FOOTPRINT; dz++) {
				if (dx * dx + dz * dz > FOOTPRINT * FOOTPRINT + 4) {
					continue;
				}
				level.setBlock(new BlockPos(spot.x() + dx, spot.y() - 1, spot.z() + dz), platform, 3);
				for (int dy = 0; dy < HEIGHT; dy++) {
					BlockPos cell = new BlockPos(spot.x() + dx, spot.y() + dy, spot.z() + dz);
					if (!level.getBlockState(cell).isAir()) {
						level.setBlock(cell, air, 3);
					}
				}
			}
		}
		BlockPos center = new BlockPos(spot.x(), spot.y(), spot.z());
		level.setBlock(center, ModBlocks.STAR_ALTAR.get().defaultBlockState(), 3);
		BlockState pillar = ModBlocks.CONSTELLATION_PILLAR.get().defaultBlockState();
		for (BlockPos pos : StarAltarBlock.pillarPositions(center)) {
			level.setBlock(pos, pillar, 3);
		}
		StarAltarBlock.setRingCharge(level, center, charged);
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
			if (y + HEIGHT + 1 >= level.getMaxBuildHeight() || y - 2 <= level.getMinBuildHeight()) {
				return false;
			}
			BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
			for (int ix = x - FOOTPRINT; ix <= x + FOOTPRINT; ix++) {
				for (int iz = z - FOOTPRINT; iz <= z + FOOTPRINT; iz++) {
					if (!level.getWorldBorder().isWithinBounds(ix, iz)) {
						return false;
					}
					for (int iy = y - 1; iy <= y + HEIGHT; iy++) {
						cursor.set(ix, iy, iz);
						if (!level.getBlockState(cursor).getFluidState().isEmpty()) {
							return false;
						}
					}
				}
			}
			return true;
		}
	}
}
