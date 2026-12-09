package dev.santiagosantofimio.duskholm.fabric;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platform;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class FabricPlatform implements Platform {

	@Override
	public Supplier<Block> registerBlock(String name, Supplier<Block> factory) {
		Block block = Registry.register(BuiltInRegistries.BLOCK, DuskholmMod.id(name), factory.get());
		return () -> block;
	}

	@Override
	public Supplier<Item> registerItem(String name, Supplier<Item> factory) {
		Item item = Registry.register(BuiltInRegistries.ITEM, DuskholmMod.id(name), factory.get());
		return () -> item;
	}

	@Override
	public Supplier<CreativeModeTab> registerCreativeTab(String name, Supplier<CreativeModeTab> factory) {
		CreativeModeTab tab = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, DuskholmMod.id(name), factory.get());
		return () -> tab;
	}
}
