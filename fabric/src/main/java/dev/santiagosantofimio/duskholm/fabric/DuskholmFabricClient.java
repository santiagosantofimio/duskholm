package dev.santiagosantofimio.duskholm.fabric;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public final class DuskholmFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DUSK_PORTAL.get(), RenderType.translucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DUSKWOOD_LEAVES.get(), RenderType.cutoutMipped());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GLOW_BLOOM.get(), RenderType.cutout());
	}
}
