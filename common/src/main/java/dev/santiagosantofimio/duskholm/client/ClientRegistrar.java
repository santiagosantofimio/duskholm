package dev.santiagosantofimio.duskholm.client;

import java.util.function.Supplier;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public interface ClientRegistrar {

	<T extends Entity> void renderer(Supplier<EntityType<T>> type, EntityRendererProvider<T> provider);
}
