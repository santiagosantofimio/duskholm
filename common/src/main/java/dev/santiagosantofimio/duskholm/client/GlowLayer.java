package dev.santiagosantofimio.duskholm.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

final class GlowLayer extends EyesLayer<CreatureState, EntityModel<CreatureState>> {

	private final RenderType type;

	GlowLayer(RenderLayerParent<CreatureState, EntityModel<CreatureState>> parent, Identifier texture) {
		super(parent);
		this.type = RenderTypes.eyes(texture);
	}

	@Override
	public RenderType renderType() {
		return type;
	}
}
