package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.platform.Platforms;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModTabs {

	public static CreativeModeTab MAIN;

	private ModTabs() {
	}

	public static void register() {
		MAIN = Platforms.get().createCreativeTab("main", () -> new ItemStack(ModItems.DUSK_SHARD.get()));
	}
}
