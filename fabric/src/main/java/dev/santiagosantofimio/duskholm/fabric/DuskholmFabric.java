package dev.santiagosantofimio.duskholm.fabric;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import net.fabricmc.api.ModInitializer;

public final class DuskholmFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		Platforms.set(new FabricPlatform());
		DuskholmMod.init();
	}
}
