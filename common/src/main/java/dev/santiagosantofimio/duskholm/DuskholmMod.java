package dev.santiagosantofimio.duskholm;

import dev.santiagosantofimio.duskholm.registry.ModFeatures;
import dev.santiagosantofimio.duskholm.registry.ModSounds;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.registry.ModEntities;
import dev.santiagosantofimio.duskholm.registry.ModItems;
import dev.santiagosantofimio.duskholm.registry.ModTabs;
import net.minecraft.resources.Identifier;

public final class DuskholmMod {

	public static final String MOD_ID = "duskholm";

	private DuskholmMod() {
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static void init() {
		ModSounds.register();
		ModFeatures.register();
		ModBlocks.register();
		ModEntities.register();
		ModItems.register();
		ModTabs.register();
	}
}
