package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public final class ModArmorMaterials {

	public static Supplier<Holder<ArmorMaterial>> DUSKITE;
	public static Supplier<Holder<ArmorMaterial>> SOVEREIGN_DUSKITE;

	private ModArmorMaterials() {
	}

	public static void register() {
		DUSKITE = Platforms.get().registerArmorMaterial("duskite", () -> {
			Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
			defense.put(ArmorItem.Type.BOOTS, 3);
			defense.put(ArmorItem.Type.LEGGINGS, 6);
			defense.put(ArmorItem.Type.CHESTPLATE, 8);
			defense.put(ArmorItem.Type.HELMET, 3);
			defense.put(ArmorItem.Type.BODY, 11);
			return new ArmorMaterial(defense, 12, SoundEvents.ARMOR_EQUIP_DIAMOND,
					() -> Ingredient.of(ModItems.DUSKITE_INGOT.get()),
					List.of(new ArmorMaterial.Layer(DuskholmMod.id("duskite"))), 2.0F, 0.0F);
		});
		SOVEREIGN_DUSKITE = Platforms.get().registerArmorMaterial("sovereign_duskite", () -> {
			Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
			defense.put(ArmorItem.Type.BOOTS, 3);
			defense.put(ArmorItem.Type.LEGGINGS, 6);
			defense.put(ArmorItem.Type.CHESTPLATE, 8);
			defense.put(ArmorItem.Type.HELMET, 3);
			defense.put(ArmorItem.Type.BODY, 11);
			return new ArmorMaterial(defense, 15, SoundEvents.ARMOR_EQUIP_NETHERITE,
					() -> Ingredient.of(ModItems.DUSKITE_INGOT.get()),
					List.of(new ArmorMaterial.Layer(DuskholmMod.id("sovereign_duskite"))), 3.0F, 0.1F);
		});
	}
}
