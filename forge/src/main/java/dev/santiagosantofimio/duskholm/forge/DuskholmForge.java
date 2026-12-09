package dev.santiagosantofimio.duskholm.forge;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.command.DuskholmCommands;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(DuskholmMod.MOD_ID)
public final class DuskholmForge {
	public DuskholmForge() {
		IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
		Platforms.set(new ForgePlatform(modBus));
		DuskholmMod.init();
		MinecraftForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> DuskholmCommands.register(event.getDispatcher()));
		if (FMLEnvironment.dist == Dist.CLIENT) {
			DuskholmForgeClient.register(modBus);
		}
	}
}
