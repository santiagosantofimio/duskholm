package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import java.util.Random;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class MarshPoolFeature extends Feature<NoneFeatureConfiguration> {

	public MarshPoolFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		Random random = context.random();
		BlockPos base = context.origin();

		BlockPos surface = base.below();
		if (!level.getBlockState(surface).is(Blocks.MOSS_BLOCK)) {
			return false;
		}
		int radius = 3 + random.nextInt(3);
		boolean placed = false;
		for (int x = -radius; x <= radius; x++) {
			for (int z = -radius; z <= radius; z++) {
				if (x * x + z * z > radius * radius - random.nextInt(4)) {
					continue;
				}
				BlockPos pos = surface.offset(x, 0, z);
				if (!holdsWater(level, pos)) {
					continue;
				}
				setBlock(level, pos, Blocks.WATER.defaultBlockState());
				setBlock(level, pos.above(), Blocks.AIR.defaultBlockState());
				if (random.nextInt(7) == 0) {
					setBlock(level, pos.above(), ModBlocks.SPECTRAL_LILY.get().defaultBlockState());
				}
				placed = true;
			}
		}
		return placed;
	}

	private static boolean holdsWater(WorldGenLevel level, BlockPos pos) {
		if (!level.getBlockState(pos).is(Blocks.MOSS_BLOCK) || !level.getBlockState(pos.below()).getMaterial().isSolid()
				|| level.getBlockState(pos.above()).getMaterial().isSolid()) {
			return false;
		}
		for (Direction side : Direction.Plane.HORIZONTAL) {
			BlockPos neighbor = pos.relative(side);
			if (!level.getBlockState(neighbor).getMaterial().isSolid() && !level.getFluidState(neighbor).isSource()) {
				return false;
			}
		}
		return true;
	}
}
