package dev.santiagosantofimio.duskholm.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.entity.DuskSovereignEntity;
import dev.santiagosantofimio.duskholm.entity.GlimmerhenEntity;
import dev.santiagosantofimio.duskholm.entity.GloomhornEntity;
import dev.santiagosantofimio.duskholm.entity.ShadeEntity;
import dev.santiagosantofimio.duskholm.registry.ModEntities;
import net.minecraft.client.model.ChickenModel;
import net.minecraft.client.model.CowModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class ModRenderers {

	private static final ResourceLocation GLIMMERHEN = DuskholmMod.id("textures/entity/glimmerhen.png");
	private static final ResourceLocation GLOOMHORN = DuskholmMod.id("textures/entity/gloomhorn.png");
	private static final ResourceLocation SHADE = DuskholmMod.id("textures/entity/shade.png");
	private static final ResourceLocation SOVEREIGN = DuskholmMod.id("textures/entity/dusk_sovereign.png");

	private ModRenderers() {
	}

	public static void register(ClientRegistrar registrar) {
		registrar.renderer(ModEntities.GLIMMERHEN, dispatcher -> new MobRenderer<GlimmerhenEntity, ChickenModel<GlimmerhenEntity>>(
				dispatcher, new ChickenModel<GlimmerhenEntity>(), 0.3F) {
			@Override
			public ResourceLocation getTextureLocation(GlimmerhenEntity entity) {
				return GLIMMERHEN;
			}
		});
		registrar.renderer(ModEntities.GLOOMHORN, dispatcher -> new MobRenderer<GloomhornEntity, CowModel<GloomhornEntity>>(
				dispatcher, new CowModel<GloomhornEntity>(), 0.7F) {
			@Override
			public ResourceLocation getTextureLocation(GloomhornEntity entity) {
				return GLOOMHORN;
			}
		});
		registrar.renderer(ModEntities.SHADE, dispatcher -> new HumanoidMobRenderer<ShadeEntity, HumanoidModel<ShadeEntity>>(
				dispatcher, new HumanoidModel<ShadeEntity>(0.0F), 0.5F) {
			@Override
			public ResourceLocation getTextureLocation(ShadeEntity entity) {
				return SHADE;
			}
		});
		registrar.renderer(ModEntities.DUSK_SOVEREIGN, dispatcher -> new HumanoidMobRenderer<DuskSovereignEntity, HumanoidModel<DuskSovereignEntity>>(
				dispatcher, new HumanoidModel<DuskSovereignEntity>(0.0F), 1.0F) {
			@Override
			protected void scale(DuskSovereignEntity entity, PoseStack poseStack, float partialTick) {
				poseStack.scale(1.9F, 1.9F, 1.9F);
			}

			@Override
			public ResourceLocation getTextureLocation(DuskSovereignEntity entity) {
				return SOVEREIGN;
			}
		});
	}
}
