package dev.santiagosantofimio.duskholm.world;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import java.util.Random;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class DuskwoodTreeFeature extends Feature<NoneFeatureConfiguration> {

	private static final int LEAF_RADIUS = 2;

	public DuskwoodTreeFeature() {
		super(NoneFeatureConfiguration.CODEC);
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator generator, Random random, BlockPos pos, NoneFeatureConfiguration config) {
		BlockState ground = level.getBlockState(pos.below());
		if (!ground.is(ModBlocks.DUSK_SOIL.get()) && !ground.is(ModBlocks.GLOAM_TURF.get())) {
			return false;
		}
		int height = 5 + random.nextInt(3);
		if (pos.getY() + height + 2 >= level.getMaxBuildHeight()) {
			return false;
		}
		for (int y = 0; y <= height + 1; y++) {
			if (!canReplace(level.getBlockState(pos.above(y)))) {
				return false;
			}
		}
		BlockState log = ModBlocks.DUSKWOOD_LOG.get().defaultBlockState();
		BlockState leaves = ModBlocks.DUSKWOOD_LEAVES.get().defaultBlockState();
		for (int y = height - 2; y <= height + 1; y++) {
			int radius = y >= height ? LEAF_RADIUS - (y - height + 1) + 1 : LEAF_RADIUS;
			for (int dx = -radius; dx <= radius; dx++) {
				for (int dz = -radius; dz <= radius; dz++) {
					boolean corner = Math.abs(dx) == radius && Math.abs(dz) == radius;
					BlockPos target = pos.offset(dx, y, dz);
					if ((!corner || random.nextInt(2) == 0) && canReplace(level.getBlockState(target))) {
						level.setBlock(target, leaves, 3);
					}
				}
			}
		}
		for (int y = 0; y < height; y++) {
			level.setBlock(pos.above(y), log, 3);
		}
		return true;
	}

	private static boolean canReplace(BlockState state) {
		return state.isAir() || state.is(ModBlocks.DUSKWOOD_LEAVES.get()) || state.is(ModBlocks.GLOW_BLOOM.get());
	}
}
