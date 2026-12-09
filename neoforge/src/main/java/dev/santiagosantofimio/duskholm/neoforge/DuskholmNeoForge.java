package dev.santiagosantofimio.duskholm.neoforge;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(DuskholmMod.MOD_ID)
public final class DuskholmNeoForge {

	public DuskholmNeoForge(IEventBus modEventBus) {
		Platforms.set(new NeoForgePlatform(modEventBus));
		DuskholmMod.init();
	}
}
