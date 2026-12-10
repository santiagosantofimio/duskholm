package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.registry.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public final class DuskiteArmorMaterial implements ArmorMaterial {

	public static final DuskiteArmorMaterial INSTANCE = new DuskiteArmorMaterial("duskite", 35, 12,
			SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F);
	public static final DuskiteArmorMaterial SOVEREIGN = new DuskiteArmorMaterial("sovereign_duskite", 40, 15,
			SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F);

	private static final int[] BASE_DURABILITY = {13, 15, 16, 11};
	private static final int[] DEFENSE = {3, 6, 8, 3};

	private final String name;
	private final int durabilityFactor;
	private final int enchantmentValue;
	private final SoundEvent equipSound;
	private final float toughness;
	private final float knockbackResistance;

	private DuskiteArmorMaterial(String name, int durabilityFactor, int enchantmentValue, SoundEvent equipSound,
			float toughness, float knockbackResistance) {
		this.name = name;
		this.durabilityFactor = durabilityFactor;
		this.enchantmentValue = enchantmentValue;
		this.equipSound = equipSound;
		this.toughness = toughness;
		this.knockbackResistance = knockbackResistance;
	}

	private static int index(EquipmentSlot slot) {
		return slot.getIndex();
	}

	@Override
	public int getDurabilityForSlot(EquipmentSlot slot) {
		return BASE_DURABILITY[index(slot)] * durabilityFactor;
	}

	@Override
	public int getDefenseForSlot(EquipmentSlot slot) {
		return DEFENSE[index(slot)];
	}

	@Override
	public int getEnchantmentValue() {
		return enchantmentValue;
	}

	@Override
	public SoundEvent getEquipSound() {
		return equipSound;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return Ingredient.of(ModItems.DUSKITE_INGOT.get());
	}

	@Override
	public String getName() {
		return "duskholm_" + name;
	}

	@Override
	public float getToughness() {
		return toughness;
	}

	@Override
	public float getKnockbackResistance() {
		return knockbackResistance;
	}
}
