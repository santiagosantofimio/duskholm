package dev.santiagosantofimio.duskholm.forge;

import dev.santiagosantofimio.duskholm.client.ClientRegistrar;
import dev.santiagosantofimio.duskholm.client.ModRenderers;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public final class DuskholmForgeClient {

	private DuskholmForgeClient() {
	}

	public static void init(IEventBus modBus) {
		modBus.addListener(DuskholmForgeClient::setup);
	}

	private static void setup(FMLClientSetupEvent event) {
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.DUSK_PORTAL.get(), RenderType.translucent());
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.DUSKWOOD_LEAVES.get(), RenderType.cutoutMipped());
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.GLOW_BLOOM.get(), RenderType.cutout());
		ModRenderers.register(new ClientRegistrar() {
			@Override
			public <T extends Entity> void renderer(Supplier<EntityType<T>> type, Function<EntityRenderDispatcher, EntityRenderer<? super T>> factory) {
				RenderingRegistry.registerEntityRenderingHandler(type.get(), factory::apply);
			}
		});
	}
}
