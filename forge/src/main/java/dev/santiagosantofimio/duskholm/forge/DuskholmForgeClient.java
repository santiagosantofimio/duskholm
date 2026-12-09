package dev.santiagosantofimio.duskholm.forge;

import dev.santiagosantofimio.duskholm.client.ClientRegistrar;
import dev.santiagosantofimio.duskholm.client.ModRenderers;
import java.util.function.Supplier;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;

final class DuskholmForgeClient {
	private DuskholmForgeClient() {
	}

	static void register(IEventBus modBus) {
		modBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> ModRenderers.register(new ClientRegistrar() {
			@Override
			public <T extends Entity> void renderer(Supplier<EntityType<T>> type, EntityRendererProvider<T> provider) {
				event.registerEntityRenderer(type.get(), provider);
			}
		}));
	}
}
