package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class GloamWillowFeature extends Feature<NoneFeatureConfiguration> {

	public GloamWillowFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos base = context.origin();
		if (!level.getBlockState(base.below()).is(ModBlocks.GLOAM_TURF.get())) {
			return false;
		}
		int height = 11 + random.nextInt(7);
		Direction lean = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		BlockPos.MutableBlockPos trunk = base.mutable();
		for (int y = 0; y < height; y++) {
			if (y > 3 && y % 4 == 0) {
				trunk.move(lean);
			}
			for (int x = 0; x < 2; x++) {
				for (int z = 0; z < 2; z++) {
					log(level, trunk.offset(x, 0, z), Direction.Axis.Y);
				}
			}
			trunk.move(Direction.UP);
		}
		for (Direction side : Direction.Plane.HORIZONTAL) {
			BlockPos root = base.relative(side, side.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 2 : 1);
			log(level, root, side.getAxis());
			log(level, root.below(), Direction.Axis.Y);
		}
		BlockPos top = trunk.immutable();
		crown(level, random, top, 5);
		for (Direction side : Direction.Plane.HORIZONTAL) {
			BlockPos tip = top.below(2 + random.nextInt(4));
			int reach = 3 + random.nextInt(3);
			for (int step = 1; step <= reach; step++) {
				tip = tip.relative(side);
				if (step % 2 == 0) {
					tip = tip.above();
				}
				log(level, tip, side.getAxis());
			}
			crown(level, random, tip.above(), 3);
		}
		return true;
	}

	private void crown(WorldGenLevel level, RandomSource random, BlockPos centre, int radius) {
		BlockState leaves = ModBlocks.DUSKWOOD_LEAVES.get().defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
		for (int x = -radius; x <= radius; x++) {
			for (int z = -radius; z <= radius; z++) {
				for (int y = -1; y <= 2; y++) {
					double reach = (x * x + z * z) / (double) (radius * radius) + (y * y) / 5.0;
					if (reach > 1.0 || reach > 0.8 && random.nextBoolean()) {
						continue;
					}
					BlockPos pos = centre.offset(x, y, z);
					if (!level.isEmptyBlock(pos)) {
						continue;
					}
					setBlock(level, pos, leaves);
					if (y == -1 && random.nextInt(6) == 0) {
						Vines.hang(level, ModBlocks.LANTERN_VINE.get(), pos.below(), 2 + random.nextInt(5));
					}
				}
			}
		}
	}

	private void log(WorldGenLevel level, BlockPos pos, Direction.Axis axis) {
		BlockState current = level.getBlockState(pos);
		if (current.canBeReplaced() || current.is(ModBlocks.DUSKWOOD_LEAVES.get()) || current.is(ModBlocks.GLOAM_TURF.get())) {
			setBlock(level, pos, ModBlocks.DUSKWOOD_LOG.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis));
		}
	}
}
