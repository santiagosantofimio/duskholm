package dev.santiagosantofimio.duskholm.fabric;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public final class DuskholmFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DUSK_PORTAL.get(), RenderType.translucent());
	}
}
