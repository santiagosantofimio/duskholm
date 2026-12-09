package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.item.DuskiteTier;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import dev.santiagosantofimio.duskholm.item.DuskiteArmorMaterial;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import dev.santiagosantofimio.duskholm.item.DuskiteHoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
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

	private static Supplier<Item> item(String name, Supplier<Item> factory) {
		Supplier<Item> registered = Platforms.get().registerItem(name, factory);
		ALL.add(registered);
		return registered;
	}

	private static Supplier<Item> blockItem(String name, Supplier<Block> block) {
		return item(name, () -> new BlockItem(block.get(), props()));
	}

	private static Item.Properties props() {
		return new Item.Properties().tab(ModTabs.MAIN);
	}

	private static Supplier<Item> armor(String name, EquipmentSlot slot) {
		return item(name, () -> new ArmorItem(DuskiteArmorMaterial.INSTANCE, slot, props()));
	}

	private static Supplier<Item> egg(String name, Supplier<? extends EntityType<? extends Mob>> type, int primary, int secondary) {
		return item(name, () -> Platforms.get().createSpawnEgg(type, primary, secondary, props()));
	}

	public static void register() {
		DuskiteTier tier = DuskiteTier.INSTANCE;
		DUSK_SHARD = item("dusk_shard", () -> new Item(props().stacksTo(16)));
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
		RAW_DUSKITE = item("raw_duskite", () -> new Item(props()));
		DUSKITE_INGOT = item("duskite_ingot", () -> new Item(props()));
		DUSKITE_SWORD = item("duskite_sword", () -> new SwordItem(tier, 3, -2.4F, props()));
		DUSKITE_PICKAXE = item("duskite_pickaxe", () -> new PickaxeItem(tier, 1, -2.8F, props()) {
		});
		DUSKITE_AXE = item("duskite_axe", () -> new AxeItem(tier, 5.0F, -3.0F, props()) {
		});
		DUSKITE_SHOVEL = item("duskite_shovel", () -> new ShovelItem(tier, 1.5F, -3.0F, props()));
		DUSKITE_HOE = item("duskite_hoe", () -> new DuskiteHoeItem(tier, -3, 0.0F, props()));
		DUSKITE_HELMET = armor("duskite_helmet", EquipmentSlot.HEAD);
		DUSKITE_CHESTPLATE = armor("duskite_chestplate", EquipmentSlot.CHEST);
		DUSKITE_LEGGINGS = armor("duskite_leggings", EquipmentSlot.LEGS);
		DUSKITE_BOOTS = armor("duskite_boots", EquipmentSlot.FEET);
		HEART_OF_DUSK = item("heart_of_dusk", () -> new Item(props().rarity(Rarity.EPIC).fireResistant().stacksTo(1)));
		GLIMMERHEN_SPAWN_EGG = egg("glimmerhen_spawn_egg", ModEntities.GLIMMERHEN, 0x6A3FA0, 0x7DE0FF);
		GLOOMHORN_SPAWN_EGG = egg("gloomhorn_spawn_egg", ModEntities.GLOOMHORN, 0x3A2A5E, 0xB59CF0);
		SHADE_SPAWN_EGG = egg("shade_spawn_egg", ModEntities.SHADE, 0x1B1440, 0x9F6AE0);
		DUSK_SOVEREIGN_SPAWN_EGG = egg("dusk_sovereign_spawn_egg", ModEntities.DUSK_SOVEREIGN, 0x0E0A24, 0xFF5CA8);
	}
}
