package dev.santiagosantofimio.duskholm.client;

import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public interface ClientRegistrar {

	<T extends Entity> void renderer(Supplier<EntityType<T>> type, Function<EntityRenderDispatcher, EntityRenderer<? super T>> factory);
}
