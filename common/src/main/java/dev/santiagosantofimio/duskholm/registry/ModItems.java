package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.item.DuskiteTier;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.ArmorType;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

public final class ModItems {

	public static final List<Supplier<Item>> ALL = new ArrayList<>();

	public static Supplier<Item> DUSK_SHARD;
	public static Supplier<Item> STAR_ALTAR;
	public static Supplier<Item> CONSTELLATION_PILLAR;
	public static Supplier<Item> DUSK_STONE;
	public static Supplier<Item> DUSK_SOIL;
	public static Supplier<Item> DUSKWOOD_LOG;
	public static Supplier<Item> DUSKWOOD_PLANKS;
	public static Supplier<Item> DUSKWOOD_LEAVES;
	public static Supplier<Item> GLOW_BLOOM;
	public static Supplier<Item> DUSK_CRYSTAL_BLOCK;
	public static Supplier<Item> DUSKITE_ORE;
	public static Supplier<Item> DEEPSLATE_DUSKITE_ORE;
	public static Supplier<Item> DUSKITE_BLOCK;
	public static Supplier<Item> RAW_DUSKITE;
	public static Supplier<Item> DUSKITE_INGOT;
	public static Supplier<Item> DUSKITE_SWORD;
	public static Supplier<Item> DUSKITE_PICKAXE;
	public static Supplier<Item> DUSKITE_AXE;
	public static Supplier<Item> DUSKITE_SHOVEL;
	public static Supplier<Item> DUSKITE_HOE;
	public static Supplier<Item> DUSKITE_HELMET;
	public static Supplier<Item> DUSKITE_CHESTPLATE;
	public static Supplier<Item> DUSKITE_LEGGINGS;
	public static Supplier<Item> DUSKITE_BOOTS;
	public static Supplier<Item> HEART_OF_DUSK;
	public static Supplier<Item> GLIMMERHEN_SPAWN_EGG;
	public static Supplier<Item> GLOOMHORN_SPAWN_EGG;
	public static Supplier<Item> SHADE_SPAWN_EGG;
	public static Supplier<Item> DUSK_SOVEREIGN_SPAWN_EGG;

	private ModItems() {
	}

	private static Item.Properties props(String name) {
		return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, DuskholmMod.id(name)));
	}

	private static Supplier<Item> item(String name, Function<Item.Properties, Item> factory) {
		Supplier<Item> registered = Platforms.get().registerItem(name, () -> factory.apply(props(name)));
		ALL.add(registered);
		return registered;
	}

	private static Supplier<Item> blockItem(String name, Supplier<Block> block) {
		return item(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
	}

	private static Supplier<Item> armor(String name, ArmorType type) {
		return item(name, properties -> new Item(properties.humanoidArmor(ModArmorMaterials.DUSKITE, type)));
	}

	public static void register() {
		ToolMaterial tier = DuskiteTier.MATERIAL;
		DUSK_SHARD = item("dusk_shard", properties -> new Item(properties.stacksTo(16)));
		STAR_ALTAR = blockItem("star_altar", ModBlocks.STAR_ALTAR);
		CONSTELLATION_PILLAR = blockItem("constellation_pillar", ModBlocks.CONSTELLATION_PILLAR);
		DUSK_STONE = blockItem("dusk_stone", ModBlocks.DUSK_STONE);
		DUSK_SOIL = blockItem("dusk_soil", ModBlocks.DUSK_SOIL);
		DUSKWOOD_LOG = blockItem("duskwood_log", ModBlocks.DUSKWOOD_LOG);
		DUSKWOOD_PLANKS = blockItem("duskwood_planks", ModBlocks.DUSKWOOD_PLANKS);
		DUSKWOOD_LEAVES = blockItem("duskwood_leaves", ModBlocks.DUSKWOOD_LEAVES);
		GLOW_BLOOM = blockItem("glow_bloom", ModBlocks.GLOW_BLOOM);
		DUSK_CRYSTAL_BLOCK = blockItem("dusk_crystal_block", ModBlocks.DUSK_CRYSTAL_BLOCK);
		DUSKITE_ORE = blockItem("duskite_ore", ModBlocks.DUSKITE_ORE);
		DEEPSLATE_DUSKITE_ORE = blockItem("deepslate_duskite_ore", ModBlocks.DEEPSLATE_DUSKITE_ORE);
		DUSKITE_BLOCK = blockItem("duskite_block", ModBlocks.DUSKITE_BLOCK);
		RAW_DUSKITE = item("raw_duskite", Item::new);
		DUSKITE_INGOT = item("duskite_ingot", Item::new);
		DUSKITE_SWORD = item("duskite_sword", properties -> new Item(properties.sword(tier, 3.0F, -2.4F)));
		DUSKITE_PICKAXE = item("duskite_pickaxe", properties -> new Item(properties.pickaxe(tier, 1.0F, -2.8F)));
		DUSKITE_AXE = item("duskite_axe", properties -> new AxeItem(tier, 5.0F, -3.0F, properties));
		DUSKITE_SHOVEL = item("duskite_shovel", properties -> new ShovelItem(tier, 1.5F, -3.0F, properties));
		DUSKITE_HOE = item("duskite_hoe", properties -> new HoeItem(tier, -3.0F, 0.0F, properties));
		DUSKITE_HELMET = armor("duskite_helmet", ArmorType.HELMET);
		DUSKITE_CHESTPLATE = armor("duskite_chestplate", ArmorType.CHESTPLATE);
		DUSKITE_LEGGINGS = armor("duskite_leggings", ArmorType.LEGGINGS);
		DUSKITE_BOOTS = armor("duskite_boots", ArmorType.BOOTS);
		HEART_OF_DUSK = item("heart_of_dusk", properties -> new Item(properties.rarity(Rarity.EPIC).fireResistant().stacksTo(1)));
		GLIMMERHEN_SPAWN_EGG = item("glimmerhen_spawn_egg",
				properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.GLIMMERHEN.get())));
		GLOOMHORN_SPAWN_EGG = item("gloomhorn_spawn_egg",
				properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.GLOOMHORN.get())));
		SHADE_SPAWN_EGG = item("shade_spawn_egg",
				properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.SHADE.get())));
		DUSK_SOVEREIGN_SPAWN_EGG = item("dusk_sovereign_spawn_egg",
				properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.DUSK_SOVEREIGN.get())));
	}
}
