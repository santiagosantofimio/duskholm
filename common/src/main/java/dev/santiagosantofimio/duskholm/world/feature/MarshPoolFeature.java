package dev.santiagosantofimio.duskholm.world.feature;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import java.util.Random;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class MarshPoolFeature extends Feature<NoneFeatureConfiguration> {

	public MarshPoolFeature() {
		super(NoneFeatureConfiguration.CODEC);
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator generator, Random random, BlockPos base,
			NoneFeatureConfiguration config) {

		BlockPos surface = base.below();
		if (!level.getBlockState(surface).is(Blocks.SOUL_SOIL)) {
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
		if (!level.getBlockState(pos).is(Blocks.SOUL_SOIL) || !level.getBlockState(pos.below()).getMaterial().isSolid()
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
