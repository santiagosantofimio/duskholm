package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class CrystalSpireFeature extends Feature<NoneFeatureConfiguration> {

	public CrystalSpireFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos base = context.origin();

		if (!level.getBlockState(base.below()).is(ModBlocks.PRISM_SOIL.get())) {
			return false;
		}
		int spikes = 2 + random.nextInt(4);
		for (int spike = 0; spike < spikes; spike++) {
			BlockState crystal = (random.nextInt(3) == 0 ? ModBlocks.ROSE_CRYSTAL_BLOCK.get() : ModBlocks.DUSK_CRYSTAL_BLOCK.get())
					.defaultBlockState();
			int height = spike == 0 ? 9 + random.nextInt(9) : 3 + random.nextInt(6);
			double leanX = spike == 0 ? 0.0 : (random.nextDouble() - 0.5) * 0.8;
			double leanZ = spike == 0 ? 0.0 : (random.nextDouble() - 0.5) * 0.8;
			BlockPos root = spike == 0 ? base : base.offset(random.nextInt(5) - 2, 0, random.nextInt(5) - 2);
			for (int y = -2; y < height; y++) {
				int thickness = y < height / 2 ? (spike == 0 ? 1 : 0) : 0;
				for (int x = -thickness; x <= thickness; x++) {
					for (int z = -thickness; z <= thickness; z++) {
						if (thickness > 0 && Math.abs(x) + Math.abs(z) > 1) {
							continue;
						}
						BlockPos pos = root.offset(x + (int) Math.round(leanX * y), y, z + (int) Math.round(leanZ * y));
						if (level.getBlockState(pos).canBeReplaced() || y < 0) {
							setBlock(level, pos, crystal);
						}
					}
				}
			}
		}
		return true;
	}
}
