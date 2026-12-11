package dev.santiagosantofimio.duskholm.world.feature;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.LootTable;

public final class HollowObeliskFeature extends Feature<NoneFeatureConfiguration> {

	public HollowObeliskFeature(Codec<NoneFeatureConfiguration> codec) {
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
		for (int x = -3; x <= 3; x++) {
			for (int z = -3; z <= 3; z++) {
				if (Math.abs(x) + Math.abs(z) > 4) {
					continue;
				}
				setBlock(level, base.offset(x, -1, z), Blocks.DEEPSLATE_TILES.defaultBlockState());
				setBlock(level, base.offset(x, -2, z), ModBlocks.DUSK_STONE.get().defaultBlockState());
				for (int y = 0; y < 4; y++) {
					setBlock(level, base.offset(x, y, z), Blocks.AIR.defaultBlockState());
				}
			}
		}
		for (int y = 0; y < 9; y++) {
			boolean rune = y % 3 == 1 || y == 8;
			setBlock(level, base.above(y), (rune ? ModBlocks.RUNE_STONE.get() : Blocks.DEEPSLATE_BRICKS).defaultBlockState());
		}
		for (Direction side : Direction.Plane.HORIZONTAL) {
			BlockPos corner = base.relative(side, 3);
			setBlock(level, corner, Blocks.DEEPSLATE_BRICK_WALL.defaultBlockState());
			setBlock(level, corner.above(), ModBlocks.RUNE_STONE.get().defaultBlockState());
		}
		BlockPos chest = base.north();
		setBlock(level, chest, Blocks.CHEST.defaultBlockState());
		RandomizableContainer.setBlockEntityLootTable(level, random, chest,
				ResourceKey.create(Registries.LOOT_TABLE, DuskholmMod.id("chests/obelisk")));
		return true;
	}
}
