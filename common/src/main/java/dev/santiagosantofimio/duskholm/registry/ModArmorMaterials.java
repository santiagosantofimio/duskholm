package dev.santiagosantofimio.duskholm.registry;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public final class ModArmorMaterials implements ArmorMaterial {
	public static final ModArmorMaterials DUSKITE = new ModArmorMaterials();

	private static final Map<ArmorItem.Type, Integer> DEFENSE = new EnumMap<>(ArmorItem.Type.class);
	private static final Map<ArmorItem.Type, Integer> DURABILITY = new EnumMap<>(ArmorItem.Type.class);

	static {
		DEFENSE.put(ArmorItem.Type.BOOTS, 3);
		DEFENSE.put(ArmorItem.Type.LEGGINGS, 6);
		DEFENSE.put(ArmorItem.Type.CHESTPLATE, 8);
		DEFENSE.put(ArmorItem.Type.HELMET, 3);
		DURABILITY.put(ArmorItem.Type.BOOTS, 13 * 35);
		DURABILITY.put(ArmorItem.Type.LEGGINGS, 15 * 35);
		DURABILITY.put(ArmorItem.Type.CHESTPLATE, 16 * 35);
		DURABILITY.put(ArmorItem.Type.HELMET, 11 * 35);
	}

	private ModArmorMaterials() {
	}

	@Override
	public int getDurabilityForType(ArmorItem.Type type) {
		return DURABILITY.get(type);
	}

	@Override
	public int getDefenseForType(ArmorItem.Type type) {
		return DEFENSE.get(type);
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
		return "duskholm:duskite";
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
