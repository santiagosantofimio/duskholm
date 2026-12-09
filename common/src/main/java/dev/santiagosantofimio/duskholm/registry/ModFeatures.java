package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.platform.Platforms;
import dev.santiagosantofimio.duskholm.world.DuskwoodTreeFeature;
import dev.santiagosantofimio.duskholm.world.TemplateFeature;

public final class ModFeatures {

	private ModFeatures() {
	}

	public static void register() {
		Platforms.get().registerFeature("duskwood_tree", DuskwoodTreeFeature::new);
		Platforms.get().registerFeature("template", TemplateFeature::new);
	}
}
