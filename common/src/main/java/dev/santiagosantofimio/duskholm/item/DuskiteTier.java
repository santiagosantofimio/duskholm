package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.registry.ModItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public final class DuskiteTier implements Tier {

	public static final DuskiteTier INSTANCE = new DuskiteTier();

	private DuskiteTier() {
	}

	@Override
	public int getUses() {
		return 1100;
	}

	@Override
	public float getSpeed() {
		return 8.0F;
	}

	@Override
	public float getAttackDamageBonus() {
		return 3.0F;
	}

	@Override
	public TagKey<Block> getIncorrectBlocksForDrops() {
		return BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
	}

	@Override
	public int getEnchantmentValue() {
		return 12;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return Ingredient.of(ModItems.DUSKITE_INGOT.get());
	}
}
