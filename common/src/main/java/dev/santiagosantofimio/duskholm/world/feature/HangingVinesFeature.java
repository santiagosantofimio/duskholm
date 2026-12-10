package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.chunk.ChunkGenerator;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.world.GeyserLaunch;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class HangingVinesFeature implements Feature {

	private static final int ATTEMPTS = 40;
	private static final int TOP = 200;

	public static final MapCodec<HangingVinesFeature> CODEC = MapCodec.unit(HangingVinesFeature::new);

	@Override
	public MapCodec<HangingVinesFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos corner) {
		boolean placed = false;
		for (int attempt = 0; attempt < ATTEMPTS; attempt++) {
			BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(corner.getX() + random.nextInt(16), TOP,
					corner.getZ() + random.nextInt(16));
			boolean ceiling = false;
			for (int y = TOP; y > GeyserLaunch.ISLANDS_BOTTOM; y--) {
				pos.setY(y);
				boolean empty = level.isEmptyBlock(pos);
				if (empty && ceiling) {
					Vines.hang(level, ModBlocks.LANTERN_VINE.get(), pos.immutable(), 2 + random.nextInt(6));
					placed = true;
					break;
				}
				ceiling = !empty && level.getBlockState(pos).isSolid();
			}
		}
		return placed;
	}
}
