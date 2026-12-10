package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.chunk.ChunkGenerator;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class GiantGlowcapFeature implements Feature {

	public static final MapCodec<GiantGlowcapFeature> CODEC = MapCodec.unit(GiantGlowcapFeature::new);

	@Override
	public MapCodec<GiantGlowcapFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos base) {
		if (!level.getBlockState(base.below()).is(ModBlocks.GLOAM_TURF.get())) {
			return false;
		}
		int height = 6 + random.nextInt(8);
		int radius = 3 + random.nextInt(3);
		for (int y = 0; y < height + 2; y++) {
			if (level.getBlockState(base.above(y)).canBeReplaced()) {
				setBlock(level, base.above(y), ModBlocks.GLOWCAP_STEM.get().defaultBlockState());
			}
		}
		BlockPos cap = base.above(height);
		for (int x = -radius; x <= radius; x++) {
			for (int z = -radius; z <= radius; z++) {
				double flat = Math.sqrt(x * x + z * z) / (radius + 0.3);
				if (flat > 1.0) {
					continue;
				}
				int dome = (int) Math.round(Math.sqrt(1.0 - flat * flat) * radius * 0.7);
				int under = flat > 0.8 ? -1 : Math.max(0, dome - 1);
				for (int y = under; y <= dome; y++) {
					BlockPos pos = cap.offset(x, y, z);
					if (level.getBlockState(pos).canBeReplaced()) {
						setBlock(level, pos, ModBlocks.GLOWCAP_BLOCK.get().defaultBlockState());
					}
				}
				if (flat > 0.7 && random.nextInt(5) == 0) {
					Vines.hang(level, ModBlocks.LANTERN_VINE.get(), cap.offset(x, under - 1, z), 1 + random.nextInt(3));
				}
			}
		}
		return true;
	}
}
