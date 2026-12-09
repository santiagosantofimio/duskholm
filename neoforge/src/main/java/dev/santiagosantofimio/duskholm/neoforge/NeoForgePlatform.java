package dev.santiagosantofimio.duskholm.neoforge;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platform;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NeoForgePlatform implements Platform {

	private final DeferredRegister<Block> blocks = DeferredRegister.create(Registries.BLOCK, DuskholmMod.MOD_ID);
	private final DeferredRegister<Item> items = DeferredRegister.create(Registries.ITEM, DuskholmMod.MOD_ID);
	private final DeferredRegister<CreativeModeTab> tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,
			DuskholmMod.MOD_ID);

	private final DeferredRegister<ArmorMaterial> armorMaterials = DeferredRegister.create(Registries.ARMOR_MATERIAL,
			DuskholmMod.MOD_ID);

	public NeoForgePlatform(IEventBus bus) {
		blocks.register(bus);
		items.register(bus);
		tabs.register(bus);
		armorMaterials.register(bus);
	}

	@Override
	public Supplier<Block> registerBlock(String name, Supplier<Block> factory) {
		return blocks.register(name, factory);
	}

	@Override
	public Supplier<Item> registerItem(String name, Supplier<Item> factory) {
		return items.register(name, factory);
	}

	@Override
	public Supplier<CreativeModeTab> registerCreativeTab(String name, Supplier<CreativeModeTab> factory) {
		return tabs.register(name, factory);
	}

	@Override
	public Supplier<Holder<ArmorMaterial>> registerArmorMaterial(String name, Supplier<ArmorMaterial> factory) {
		Holder<ArmorMaterial> holder = armorMaterials.register(name, factory);
		return () -> holder;
	}
}
