package dev.santiagosantofimio.duskholm.neoforge.client;

import dev.santiagosantofimio.duskholm.client.TwilightEffects;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.client.ClientRegistrar;
import dev.santiagosantofimio.duskholm.client.ModRenderers;
import java.util.function.Supplier;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = DuskholmMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class NeoForgeClient {

	private NeoForgeClient() {
	}

	@SubscribeEvent
	public static void onRegisterEffects(RegisterDimensionSpecialEffectsEvent event) {
		event.register(DuskholmMod.id("twilight"), new TwilightEffects());
	}

	@SubscribeEvent
	public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		ModRenderers.register(new ClientRegistrar() {
			@Override
			public <T extends Entity> void renderer(Supplier<EntityType<T>> type, EntityRendererProvider<T> provider) {
				event.registerEntityRenderer(type.get(), provider);
			}
		});
	}
}
