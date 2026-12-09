package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.item.DuskShardItem;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public final class ModItems {

	public static Supplier<Item> PORTAL_FRAME;
	public static Supplier<Item> DUSK_SHARD;

	private ModItems() {
	}

	public static void register() {
		PORTAL_FRAME = Platforms.get().registerItem("portal_frame",
				() -> new BlockItem(ModBlocks.PORTAL_FRAME.get(), new Item.Properties()));
		DUSK_SHARD = Platforms.get().registerItem("dusk_shard",
				() -> new DuskShardItem(new Item.Properties().stacksTo(16)));
	}
}
