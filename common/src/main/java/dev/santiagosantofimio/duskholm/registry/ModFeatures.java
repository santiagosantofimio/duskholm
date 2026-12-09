package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.platform.Platforms;
import dev.santiagosantofimio.duskholm.world.feature.StructureTemplateFeature;

public final class ModFeatures {

	private ModFeatures() {
	}

	public static void register() {
		Platforms.get().registerFeature("template", StructureTemplateFeature::new);
	}
}
