package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.block.ConstellationPillarBlock;
import dev.santiagosantofimio.duskholm.block.StarAltarBlock;
import dev.santiagosantofimio.duskholm.block.GlowBloomBlock;
import java.util.function.Function;
import java.util.function.Supplier;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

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

	private static Properties props(String name) {
		return Properties.of().setId(ResourceKey.create(Registries.BLOCK, DuskholmMod.id(name)));
	}

	private static Supplier<Block> block(String name, Function<Properties, Block> factory) {
		return Platforms.get().registerBlock(name, () -> factory.apply(props(name)));
	}

	public static void register() {
		STAR_ALTAR = block("star_altar", properties -> new StarAltarBlock(properties
				.mapColor(MapColor.COLOR_PURPLE).strength(3.5F, 30.0F).sound(SoundType.AMETHYST)
				.lightLevel(state -> 8).requiresCorrectToolForDrops()));
		CONSTELLATION_PILLAR = block("constellation_pillar", properties -> new ConstellationPillarBlock(properties
				.mapColor(MapColor.COLOR_BLUE).strength(3.0F, 30.0F).sound(SoundType.DEEPSLATE_BRICKS)
				.lightLevel(state -> state.getValue(ConstellationPillarBlock.CHARGED) ? 10 : 0)
				.requiresCorrectToolForDrops()));
		DUSK_STONE = block("dusk_stone", properties -> new Block(properties
				.mapColor(MapColor.COLOR_BLUE).strength(1.5F, 6.0F).sound(SoundType.TUFF).requiresCorrectToolForDrops()));
		DUSK_SOIL = block("dusk_soil", properties -> new Block(properties
				.mapColor(MapColor.COLOR_PURPLE).strength(0.5F).sound(SoundType.MOSS)));
		DUSKWOOD_LOG = block("duskwood_log", properties -> new RotatedPillarBlock(properties
				.mapColor(MapColor.COLOR_BLUE).strength(2.0F).sound(SoundType.WOOD)));
		DUSKWOOD_PLANKS = block("duskwood_planks", properties -> new Block(properties
				.mapColor(MapColor.COLOR_BLUE).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
		DUSKWOOD_LEAVES = block("duskwood_leaves", properties -> new UntintedParticleLeavesBlock(0.01F, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties
				.mapColor(MapColor.COLOR_PURPLE).strength(0.2F).sound(SoundType.AZALEA_LEAVES).noOcclusion()
				.isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false)
				.isViewBlocking((state, level, pos, box) -> false)));
		GLOW_BLOOM = block("glow_bloom", properties -> new GlowBloomBlock(properties
				.mapColor(MapColor.COLOR_LIGHT_BLUE).noCollision().instabreak().sound(SoundType.GRASS)
				.lightLevel(state -> 10).pushReaction(PushReaction.POPPED)));
		DUSK_CRYSTAL_BLOCK = block("dusk_crystal_block", properties -> new Block(properties
				.mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5F).sound(SoundType.AMETHYST).lightLevel(state -> 12)
				.requiresCorrectToolForDrops()));
		DUSKITE_ORE = block("duskite_ore", properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
				.mapColor(MapColor.COLOR_BLUE).strength(3.0F, 3.0F).requiresCorrectToolForDrops()));
		DEEPSLATE_DUSKITE_ORE = block("deepslate_duskite_ore", properties -> new DropExperienceBlock(UniformInt.of(2, 5),
				properties.mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE)
						.requiresCorrectToolForDrops()));
		DUSKITE_BLOCK = block("duskite_block", properties -> new Block(properties
				.mapColor(MapColor.COLOR_LIGHT_BLUE).strength(5.0F, 6.0F).sound(SoundType.METAL)
				.requiresCorrectToolForDrops()));
	}
}
