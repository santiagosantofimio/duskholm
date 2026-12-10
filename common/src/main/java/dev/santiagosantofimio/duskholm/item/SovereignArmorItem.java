package dev.santiagosantofimio.duskholm.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SovereignArmorItem extends ArmorItem {

	private static final int NIGHT_VISION_TICKS = 320;
	private static final int NIGHT_VISION_REFRESH_BELOW = 260;

	public SovereignArmorItem(ArmorMaterial material, EquipmentSlot slot, Properties properties) {
		super(material, slot, properties);
	}

	public static boolean wearsFullSet(Player player) {
		for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
			if (!(player.getItemBySlot(slot).getItem() instanceof SovereignArmorItem)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
		if (level.isClientSide || !(entity instanceof Player player)) {
			return;
		}
		if (!wearsFullSet(player)) {
			return;
		}
		player.fallDistance = 0.0F;
		MobEffectInstance current = player.getEffect(MobEffects.NIGHT_VISION);
		if (current == null || current.getDuration() < NIGHT_VISION_REFRESH_BELOW) {
			player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, NIGHT_VISION_TICKS, 0, true, false, true));
		}
	}
}
