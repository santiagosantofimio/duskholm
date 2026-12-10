package dev.santiagosantofimio.duskholm.client;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.resources.ResourceLocation;

public final class TwilightEffects extends DimensionSpecialEffects.OverworldEffects {

	@Override
	public float[] getSunriseColor(float timeOfDay, float partialTicks) {
		return null;
	}

	@SuppressWarnings("unchecked")
	public static void register() {
		for (Field field : DimensionSpecialEffects.class.getDeclaredFields()) {
			if (Modifier.isStatic(field.getModifiers()) && Map.class.isAssignableFrom(field.getType())) {
				try {
					field.setAccessible(true);
					((Map<ResourceLocation, DimensionSpecialEffects>) field.get(null)).put(DuskholmMod.id("twilight"), new TwilightEffects());
				} catch (IllegalAccessException exception) {
					throw new IllegalStateException(exception);
				}
			}
		}
	}
}
