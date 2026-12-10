package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class GhostTreeFeature extends Feature<NoneFeatureConfiguration> {

	public GhostTreeFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos base = context.origin();

		if (!level.getBlockState(base.below()).is(Blocks.MUD)) {
			return false;
		}
		int height = 6 + random.nextInt(6);
		BlockPos.MutableBlockPos trunk = base.mutable();
		for (int y = 0; y < height; y++) {
			log(level, trunk, Direction.Axis.Y);
			if (y > 2 && random.nextInt(4) == 0) {
				trunk.move(Direction.Plane.HORIZONTAL.getRandomDirection(random));
				log(level, trunk, Direction.Axis.Y);
			}
			if (y > 2 && random.nextInt(2) == 0) {
				branch(level, random, trunk.immutable());
			}
			trunk.move(Direction.UP);
		}
		branch(level, random, trunk.below());
		branch(level, random, trunk.below());
		return true;
	}

	private void branch(WorldGenLevel level, RandomSource random, BlockPos start) {
		Direction side = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		BlockPos tip = start;
		int length = 2 + random.nextInt(3);
		for (int step = 0; step < length; step++) {
			tip = tip.relative(side);
			log(level, tip, side.getAxis());
			if (random.nextInt(2) == 0) {
				Vines.hang(level, ModBlocks.GHOST_MOSS.get(), tip.below(), 1 + random.nextInt(4));
			}
			if (step == length - 1) {
				tip = tip.above();
				log(level, tip, Direction.Axis.Y);
			}
		}
	}

	private void log(WorldGenLevel level, BlockPos pos, Direction.Axis axis) {
		BlockState current = level.getBlockState(pos);
		if (current.canBeReplaced()) {
			setBlock(level, pos, ModBlocks.GHOSTWOOD_LOG.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis));
		}
	}
}
