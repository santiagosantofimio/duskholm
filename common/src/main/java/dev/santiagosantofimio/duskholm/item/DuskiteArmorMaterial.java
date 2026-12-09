package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.registry.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public final class DuskiteArmorMaterial implements ArmorMaterial {

	public static final DuskiteArmorMaterial INSTANCE = new DuskiteArmorMaterial();

	private static final int[] BASE_DURABILITY = {13, 15, 16, 11};
	private static final int[] DEFENSE = {3, 6, 8, 3};

	private DuskiteArmorMaterial() {
	}

	private static int index(EquipmentSlot slot) {
		return slot.getIndex();
	}

	@Override
	public int getDurabilityForSlot(EquipmentSlot slot) {
		return BASE_DURABILITY[index(slot)] * 35;
	}

	@Override
	public int getDefenseForSlot(EquipmentSlot slot) {
		return DEFENSE[index(slot)];
	}

	@Override
	public int getEnchantmentValue() {
		return 12;
	}

	@Override
	public SoundEvent getEquipSound() {
		return SoundEvents.ARMOR_EQUIP_DIAMOND;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return Ingredient.of(ModItems.DUSKITE_INGOT.get());
	}

	@Override
	public String getName() {
		return "duskholm_duskite";
	}

	@Override
	public float getToughness() {
		return 2.0F;
	}

	@Override
	public float getKnockbackResistance() {
		return 0.0F;
	}
}
