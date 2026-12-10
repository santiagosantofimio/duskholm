package dev.santiagosantofimio.duskholm.world;

import dev.santiagosantofimio.duskholm.registry.ModSounds;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import java.util.Map;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class GeyserLaunch {

	public static final int ISLANDS_BOTTOM = 56;
	private static final int ISLANDS_TOP = 200;
	private static final int FALLBACK_Y = 100;
	private static final int SEARCH_RADIUS = 96;
	private static final int SEARCH_STEP = 4;
	private static final int WARMUP_TICKS = 20;
	private static final long GAP_RESET_TICKS = 6;
	private static final int SAFETY_EFFECT_TICKS = 100;
	private static final Map<UUID, long[]> WAITING = new ConcurrentHashMap<>();

	private GeyserLaunch() {
	}

	public static void touch(ServerLevel level, BlockPos geyser, ServerPlayer player) {
		long now = level.getGameTime();
		long[] state = WAITING.compute(player.getUUID(), (id, previous) -> previous == null || now - previous[1] > GAP_RESET_TICKS
				? new long[] {now, now}
				: new long[] {previous[0], now});
		level.sendParticles(ParticleTypes.CLOUD, geyser.getX() + 0.5, geyser.getY() + 1.0, geyser.getZ() + 0.5, 2, 0.2, 0.2, 0.2, 0.05);
		if (now - state[0] < WARMUP_TICKS) {
			return;
		}
		WAITING.remove(player.getUUID());
		Vec3 target = destination(level, geyser);
		level.playSound(null, geyser, ModSounds.GEYSER_BURST.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
		player.teleportTo(target.x, target.y, target.z);
		player.fallDistance = 0.0F;
		player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, SAFETY_EFFECT_TICKS));
		level.sendParticles(ParticleTypes.CLOUD, target.x, target.y, target.z, 30, 0.6, 0.4, 0.6, 0.05);
	}

	public static Vec3 destination(ServerLevel level, BlockPos origin) {
		DestinationSearch.Spot spot = DestinationSearch
				.find(new IslandProbe(level), origin.getX(), origin.getZ(), SEARCH_RADIUS, SEARCH_STEP)
				.orElseGet(() -> buildLedge(level, origin));
		return new Vec3(spot.x() + 0.5, spot.y(), spot.z() + 0.5);
	}

	private static DestinationSearch.Spot buildLedge(ServerLevel level, BlockPos origin) {
		for (int dx = -2; dx <= 2; dx++) {
			for (int dz = -2; dz <= 2; dz++) {
				level.setBlock(new BlockPos(origin.getX() + dx, FALLBACK_Y - 1, origin.getZ() + dz),
						ModBlocks.DUSK_STONE.get().defaultBlockState(), 3);
			}
		}
		return new DestinationSearch.Spot(origin.getX(), FALLBACK_Y, origin.getZ());
	}

	private static final class IslandProbe implements DestinationSearch.Probe {

		private final ServerLevel level;

		private IslandProbe(ServerLevel level) {
			this.level = level;
		}

		@Override
		public OptionalInt floorY(int x, int z) {
			if (!level.getWorldBorder().isWithinBounds(x, z)) {
				return OptionalInt.empty();
			}
			BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
			for (int y = ISLANDS_TOP; y > ISLANDS_BOTTOM; y--) {
				cursor.set(x, y - 1, z);
				BlockState floor = level.getBlockState(cursor);
				if (!floor.isAir()) {
					return floor.isFaceSturdy(level, cursor, Direction.UP) ? OptionalInt.of(y) : OptionalInt.empty();
				}
			}
			return OptionalInt.empty();
		}

		@Override
		public boolean isSafe(int x, int y, int z) {
			for (int dx = -1; dx <= 1; dx++) {
				for (int dz = -1; dz <= 1; dz++) {
					BlockPos feet = new BlockPos(x + dx, y, z + dz);
					BlockState floor = level.getBlockState(feet.below());
					if (!floor.isFaceSturdy(level, feet.below(), Direction.UP) || !floor.getFluidState().isEmpty()
							|| !level.getBlockState(feet).getCollisionShape(level, feet).isEmpty()
							|| !level.getBlockState(feet.above()).getCollisionShape(level, feet.above()).isEmpty()
							|| !level.getBlockState(feet).getFluidState().isEmpty()) {
						return false;
					}
				}
			}
			return true;
		}
	}
}
