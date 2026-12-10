package dev.santiagosantofimio.duskholm.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;

final class Vines {

	private Vines() {
	}

	static void hang(WorldGenLevel level, Block vine, BlockPos start, int length) {
		BlockPos pos = start;
		for (int i = 0; i < length && level.isEmptyBlock(pos); i++) {
			level.setBlock(pos, vine.defaultBlockState(), 2);
			pos = pos.below();
		}
	}
}
