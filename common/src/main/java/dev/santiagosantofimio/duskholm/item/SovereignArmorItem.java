package dev.santiagosantofimio.duskholm.item;

import net.minecraft.world.item.Item;
import net.minecraft.server.level.ServerLevel;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class SovereignArmorItem extends Item {

	private static final Identifier FALL_CUSHION = DuskholmMod.id("sovereign_set");
	private static final int NIGHT_VISION_TICKS = 320;
	private static final int NIGHT_VISION_REFRESH_BELOW = 260;

	public SovereignArmorItem(Properties properties) {
		super(properties);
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
	public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
		if (!(entity instanceof Player player)) {
			return;
		}
		boolean complete = wearsFullSet(player);
		cushionFalls(player, complete);
		if (!complete) {
			return;
		}
		MobEffectInstance current = player.getEffect(MobEffects.NIGHT_VISION);
		if (current == null || current.endsWithin(NIGHT_VISION_REFRESH_BELOW)) {
			player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, NIGHT_VISION_TICKS, 0, true, false, true));
		}
	}

	private static void cushionFalls(Player player, boolean complete) {
		AttributeInstance multiplier = player.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER);
		if (multiplier == null || multiplier.hasModifier(FALL_CUSHION) == complete) {
			return;
		}
		if (complete) {
			multiplier.addTransientModifier(new AttributeModifier(FALL_CUSHION, -1.0,
					AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
		} else {
			multiplier.removeModifier(FALL_CUSHION);
		}
	}
}
