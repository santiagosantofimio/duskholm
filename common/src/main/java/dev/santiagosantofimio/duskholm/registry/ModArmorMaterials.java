package dev.santiagosantofimio.duskholm.registry;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public final class ModArmorMaterials implements ArmorMaterial {
	public static final ModArmorMaterials DUSKITE = new ModArmorMaterials("duskholm:duskite", 35, 12,
			SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F);
	public static final ModArmorMaterials SOVEREIGN_DUSKITE = new ModArmorMaterials("duskholm:sovereign_duskite", 40, 15,
			SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F);

	private final String name;
	private final int durabilityFactor;
	private final int enchantmentValue;
	private final SoundEvent equipSound;
	private final float toughness;
	private final float knockbackResistance;
	private final Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
	private final Map<ArmorItem.Type, Integer> durability = new EnumMap<>(ArmorItem.Type.class);

	private ModArmorMaterials(String name, int durabilityFactor, int enchantmentValue, SoundEvent equipSound,
			float toughness, float knockbackResistance) {
		this.name = name;
		this.durabilityFactor = durabilityFactor;
		this.enchantmentValue = enchantmentValue;
		this.equipSound = equipSound;
		this.toughness = toughness;
		this.knockbackResistance = knockbackResistance;
		defense.put(ArmorItem.Type.BOOTS, 3);
		defense.put(ArmorItem.Type.LEGGINGS, 6);
		defense.put(ArmorItem.Type.CHESTPLATE, 8);
		defense.put(ArmorItem.Type.HELMET, 3);
		durability.put(ArmorItem.Type.BOOTS, 13 * durabilityFactor);
		durability.put(ArmorItem.Type.LEGGINGS, 15 * durabilityFactor);
		durability.put(ArmorItem.Type.CHESTPLATE, 16 * durabilityFactor);
		durability.put(ArmorItem.Type.HELMET, 11 * durabilityFactor);
	}

	@Override
	public int getDurabilityForType(ArmorItem.Type type) {
		return durability.get(type);
	}

	@Override
	public int getDefenseForType(ArmorItem.Type type) {
		return defense.get(type);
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
		return name;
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
