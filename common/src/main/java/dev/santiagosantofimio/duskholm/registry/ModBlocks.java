package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.block.ConstellationPillarBlock;
import dev.santiagosantofimio.duskholm.block.StarAltarBlock;
import dev.santiagosantofimio.duskholm.block.GlowBloomBlock;
import java.util.function.Supplier;
import net.minecraft.util.valueproviders.UniformInt;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.OreBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;

public final class ModBlocks {

	public static Supplier<Block> STAR_ALTAR;
	public static Supplier<Block> CONSTELLATION_PILLAR;
	public static Supplier<Block> DUSK_STONE;
	public static Supplier<Block> DUSK_SOIL;
	public static Supplier<Block> DUSKWOOD_LOG;
	public static Supplier<Block> DUSKWOOD_PLANKS;
	public static Supplier<Block> DUSKWOOD_LEAVES;
	public static Supplier<Block> GLOW_BLOOM;
	public static Supplier<Block> DUSK_CRYSTAL_BLOCK;
	public static Supplier<Block> DUSKITE_ORE;
	public static Supplier<Block> DEEPSLATE_DUSKITE_ORE;
	public static Supplier<Block> DUSKITE_BLOCK;

	private ModBlocks() {
	}

	private static Supplier<Block> block(String name, Supplier<Block> factory) {
		return Platforms.get().registerBlock(name, factory);
	}

	public static void register() {
		STAR_ALTAR = block("star_altar", () -> new StarAltarBlock(Properties.of(Material.STONE, MaterialColor.COLOR_PURPLE)
				.strength(3.5F, 30.0F).sound(SoundType.AMETHYST).lightLevel(state -> 8).requiresCorrectToolForDrops()));
		CONSTELLATION_PILLAR = block("constellation_pillar", () -> new ConstellationPillarBlock(
				Properties.of(Material.STONE, MaterialColor.COLOR_BLUE).strength(3.0F, 30.0F).sound(SoundType.DEEPSLATE_BRICKS)
						.lightLevel(state -> state.getValue(ConstellationPillarBlock.CHARGED) ? 10 : 0)
						.requiresCorrectToolForDrops()));
		DUSK_STONE = block("dusk_stone", () -> new Block(Properties.of(Material.STONE, MaterialColor.COLOR_BLUE).strength(1.5F, 6.0F).sound(SoundType.TUFF).requiresCorrectToolForDrops()));
		DUSK_SOIL = block("dusk_soil", () -> new Block(Properties.of(Material.DIRT, MaterialColor.COLOR_PURPLE).strength(0.5F).sound(SoundType.MOSS)));
		DUSKWOOD_LOG = block("duskwood_log", () -> new RotatedPillarBlock(Properties.of(Material.WOOD, MaterialColor.COLOR_BLUE).strength(2.0F).sound(SoundType.WOOD)));
		DUSKWOOD_PLANKS = block("duskwood_planks", () -> new Block(Properties.of(Material.WOOD, MaterialColor.COLOR_BLUE).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
		DUSKWOOD_LEAVES = block("duskwood_leaves", () -> new LeavesBlock(Properties.of(Material.LEAVES, MaterialColor.COLOR_PURPLE).strength(0.2F).sound(SoundType.AZALEA_LEAVES).noOcclusion()
				.isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false)
				.isViewBlocking((state, level, pos) -> false)));
		GLOW_BLOOM = block("glow_bloom", () -> new GlowBloomBlock(Properties.of(Material.PLANT, MaterialColor.COLOR_LIGHT_BLUE).noCollission().instabreak().sound(SoundType.GRASS)
				.lightLevel(state -> 10)));
		DUSK_CRYSTAL_BLOCK = block("dusk_crystal_block", () -> new Block(Properties.of(Material.AMETHYST, MaterialColor.COLOR_LIGHT_BLUE).strength(1.5F).sound(SoundType.AMETHYST).lightLevel(state -> 12)
				.requiresCorrectToolForDrops()));
		DUSKITE_ORE = block("duskite_ore", () -> new OreBlock(
				Properties.of(Material.STONE, MaterialColor.COLOR_BLUE).strength(3.0F, 3.0F).requiresCorrectToolForDrops(),
				UniformInt.of(2, 5)));
		DEEPSLATE_DUSKITE_ORE = block("deepslate_duskite_ore", () -> new OreBlock(
				Properties.of(Material.STONE, MaterialColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE)
						.requiresCorrectToolForDrops(),
				UniformInt.of(2, 5)));
		DUSKITE_BLOCK = block("duskite_block", () -> new Block(Properties.of(Material.METAL, MaterialColor.COLOR_LIGHT_BLUE).strength(5.0F, 6.0F).sound(SoundType.METAL)
				.requiresCorrectToolForDrops()));
	}
}
