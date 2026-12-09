package dev.santiagosantofimio.duskholm.block;

import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.OreBlock;

public class DuskiteOreBlock extends OreBlock {

	public DuskiteOreBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected int xpOnDrop(Random random) {
		return Mth.nextInt(random, 2, 5);
	}
}
