package dev.santiagosantofimio.duskholm.world;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public final class DuskholmDimensions {

	public static final ResourceKey<Level> DUSKHOLM = ResourceKey.create(Registries.DIMENSION, DuskholmMod.id("duskholm"));

	private DuskholmDimensions() {
	}

	public static boolean isPortalDimension(ResourceKey<Level> key) {
		return key.equals(DUSKHOLM) || key.equals(Level.OVERWORLD);
	}

	public static ResourceKey<Level> counterpart(ResourceKey<Level> key) {
		return key.equals(DUSKHOLM) ? Level.OVERWORLD : DUSKHOLM;
	}
}
