package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class BoneArchFeature extends Feature<NoneFeatureConfiguration> {

	public BoneArchFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos base = context.origin();

		if (!level.getBlockState(base.below()).is(ModBlocks.HOLLOW_MOSS.get())) {
			return false;
		}
		Direction along = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		Direction across = along.getClockWise();
		int ribs = 3 + random.nextInt(3);
		int half = 3 + random.nextInt(2);
		for (int rib = 0; rib < ribs; rib++) {
			BlockPos centre = base.relative(along, rib * 3);
			int tall = half + 1 - Math.abs(rib - ribs / 2) / 2;
			for (int step = 0; step <= 32; step++) {
				double angle = Math.PI * step / 32.0;
				int side = (int) Math.round(Math.cos(angle) * half);
				int up = (int) Math.round(Math.sin(angle) * tall);
				BlockPos pos = centre.relative(across, side).above(up - 1);
				if (level.getBlockState(pos).canBeReplaced()) {
					Direction.Axis axis = up >= tall ? across.getAxis() : Direction.Axis.Y;
					setBlock(level, pos, Blocks.BONE_BLOCK.defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis));
				}
			}
		}
		return true;
	}
}
