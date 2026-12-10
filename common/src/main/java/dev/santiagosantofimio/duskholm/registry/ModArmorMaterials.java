package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class ModArmorMaterials {

	public static final TagKey<Item> DUSKITE_REPAIR = TagKey.create(Registries.ITEM, DuskholmMod.id("duskite_repair"));
	public static final ResourceKey<EquipmentAsset> DUSKITE_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID,
			DuskholmMod.id("duskite"));
	public static final ArmorMaterial DUSKITE = new ArmorMaterial(35, defense(), 12, SoundEvents.ARMOR_EQUIP_DIAMOND,
			2.0F, 0.0F, DUSKITE_REPAIR, DUSKITE_ASSET);

	public static final ResourceKey<EquipmentAsset> SOVEREIGN_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID,
			DuskholmMod.id("sovereign_duskite"));
	public static final ArmorMaterial SOVEREIGN_DUSKITE = new ArmorMaterial(40, defense(), 15,
			SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F, DUSKITE_REPAIR, SOVEREIGN_ASSET);

	private ModArmorMaterials() {
	}

	private static Map<ArmorType, Integer> defense() {
		Map<ArmorType, Integer> defense = new EnumMap<>(ArmorType.class);
		defense.put(ArmorType.BOOTS, 3);
		defense.put(ArmorType.LEGGINGS, 6);
		defense.put(ArmorType.CHESTPLATE, 8);
		defense.put(ArmorType.HELMET, 3);
		defense.put(ArmorType.BODY, 11);
		return defense;
	}
}
