package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import java.util.Random;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class GiantGlowcapFeature extends Feature<NoneFeatureConfiguration> {

	public GiantGlowcapFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		Random random = context.random();
		BlockPos base = context.origin();
		if (!level.getBlockState(base.below()).is(ModBlocks.GLOAM_TURF.get())) {
			return false;
		}
		int height = 6 + random.nextInt(8);
		int radius = 3 + random.nextInt(3);
		for (int y = 0; y < height + 2; y++) {
			if (level.getBlockState(base.above(y)).getMaterial().isReplaceable()) {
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
					if (level.getBlockState(pos).getMaterial().isReplaceable()) {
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
