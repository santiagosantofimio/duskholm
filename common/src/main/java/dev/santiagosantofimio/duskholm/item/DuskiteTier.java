package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public final class DuskiteTier {

	public static final TagKey<Item> REPAIR = TagKey.create(Registries.ITEM, DuskholmMod.id("duskite_repair"));
	public static final ToolMaterial MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1100, 8.0F, 3.0F,
			12, REPAIR);

	private DuskiteTier() {
	}
}
