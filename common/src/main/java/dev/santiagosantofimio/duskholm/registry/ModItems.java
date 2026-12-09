package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.item.DuskShardItem;
import dev.santiagosantofimio.duskholm.item.DuskiteTier;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.block.Block;

public final class ModItems {

	public static final List<Supplier<Item>> ALL = new ArrayList<>();

	public static Supplier<Item> DUSK_SHARD;
	public static Supplier<Item> PORTAL_FRAME;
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

	private ModItems() {
	}

	private static Supplier<Item> item(String name, Supplier<Item> factory) {
		Supplier<Item> registered = Platforms.get().registerItem(name, factory);
		ALL.add(registered);
		return registered;
	}

	private static Supplier<Item> blockItem(String name, Supplier<Block> block) {
		return item(name, () -> new BlockItem(block.get(), new Item.Properties()));
	}

	private static Supplier<Item> armor(String name, ArmorItem.Type type) {
		return item(name, () -> new ArmorItem(ModArmorMaterials.DUSKITE.get(), type,
				new Item.Properties().durability(type.getDurability(35))));
	}

	public static void register() {
		DuskiteTier tier = DuskiteTier.INSTANCE;
		DUSK_SHARD = item("dusk_shard", () -> new DuskShardItem(new Item.Properties().stacksTo(16)));
		PORTAL_FRAME = blockItem("portal_frame", ModBlocks.PORTAL_FRAME);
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
		RAW_DUSKITE = item("raw_duskite", () -> new Item(new Item.Properties()));
		DUSKITE_INGOT = item("duskite_ingot", () -> new Item(new Item.Properties()));
		DUSKITE_SWORD = item("duskite_sword", () -> new SwordItem(tier,
				new Item.Properties().attributes(SwordItem.createAttributes(tier, 3, -2.4F))));
		DUSKITE_PICKAXE = item("duskite_pickaxe", () -> new PickaxeItem(tier,
				new Item.Properties().attributes(PickaxeItem.createAttributes(tier, 1.0F, -2.8F))));
		DUSKITE_AXE = item("duskite_axe", () -> new AxeItem(tier,
				new Item.Properties().attributes(AxeItem.createAttributes(tier, 5.0F, -3.0F))));
		DUSKITE_SHOVEL = item("duskite_shovel", () -> new ShovelItem(tier,
				new Item.Properties().attributes(ShovelItem.createAttributes(tier, 1.5F, -3.0F))));
		DUSKITE_HOE = item("duskite_hoe", () -> new HoeItem(tier,
				new Item.Properties().attributes(HoeItem.createAttributes(tier, -3.0F, 0.0F))));
		DUSKITE_HELMET = armor("duskite_helmet", ArmorItem.Type.HELMET);
		DUSKITE_CHESTPLATE = armor("duskite_chestplate", ArmorItem.Type.CHESTPLATE);
		DUSKITE_LEGGINGS = armor("duskite_leggings", ArmorItem.Type.LEGGINGS);
		DUSKITE_BOOTS = armor("duskite_boots", ArmorItem.Type.BOOTS);
	}
}
