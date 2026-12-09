package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModTabs {

	public static Supplier<CreativeModeTab> MAIN;

	private ModTabs() {
	}

	public static void register() {
		MAIN = Platforms.get().registerCreativeTab("main", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
				.title(Component.translatable("itemGroup.duskholm"))
				.icon(() -> new ItemStack(ModItems.DUSK_SHARD.get()))
				.displayItems((parameters, output) -> {
					output.accept(ModItems.DUSK_SHARD.get());
					output.accept(ModItems.PORTAL_FRAME.get());
				})
				.build());
	}
}
