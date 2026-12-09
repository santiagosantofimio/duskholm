package dev.santiagosantofimio.duskholm.platform;

import java.util.function.Supplier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public interface Platform {

	Supplier<Block> registerBlock(String name, Supplier<Block> factory);

	Supplier<Item> registerItem(String name, Supplier<Item> factory);

	Supplier<CreativeModeTab> registerCreativeTab(String name, Supplier<CreativeModeTab> factory);
}
