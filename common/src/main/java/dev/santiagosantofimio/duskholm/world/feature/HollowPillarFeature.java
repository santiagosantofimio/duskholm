package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.chunk.ChunkGenerator;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class HollowPillarFeature implements Feature {

	public static final MapCodec<HollowPillarFeature> CODEC = MapCodec.unit(HollowPillarFeature::new);

	@Override
	public MapCodec<HollowPillarFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos base) {

		if (!level.getBlockState(base.below()).is(ModBlocks.HOLLOW_MOSS.get())) {
			return false;
		}
		int height = 6 + random.nextInt(14);
		double radius = 1.5 + random.nextDouble() * 2.0;
		for (int y = -2; y < height; y++) {
			double width = radius * (1.0 - Math.max(0, y) / (double) height) + 0.2;
			int reach = (int) Math.ceil(width);
			for (int x = -reach; x <= reach; x++) {
				for (int z = -reach; z <= reach; z++) {
					if (x * x + z * z > width * width) {
						continue;
					}
					BlockPos pos = base.offset(x, y, z);
					if (level.getBlockState(pos).canBeReplaced() || y < 0) {
						boolean glows = random.nextInt(28) == 0;
						setBlock(level, pos, (glows ? ModBlocks.DUSK_CRYSTAL_BLOCK.get() : ModBlocks.DUSK_STONE.get()).defaultBlockState());
					}
				}
			}
		}
		return true;
	}
}
