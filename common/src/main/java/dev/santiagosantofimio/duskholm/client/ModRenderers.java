package dev.santiagosantofimio.duskholm.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.entity.DuskSovereignEntity;
import dev.santiagosantofimio.duskholm.entity.GlimmerhenEntity;
import dev.santiagosantofimio.duskholm.entity.GloomhornEntity;
import dev.santiagosantofimio.duskholm.entity.ShadeEntity;
import dev.santiagosantofimio.duskholm.registry.ModEntities;
import net.minecraft.client.model.animal.chicken.AdultChickenModel;
import net.minecraft.client.model.animal.chicken.ChickenModel;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.client.renderer.entity.state.CowRenderState;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public final class ModRenderers {

	private static final Identifier GLIMMERHEN = DuskholmMod.id("textures/entity/glimmerhen.png");
	private static final Identifier GLOOMHORN = DuskholmMod.id("textures/entity/gloomhorn.png");
	private static final Identifier SHADE = DuskholmMod.id("textures/entity/shade.png");
	private static final Identifier SOVEREIGN = DuskholmMod.id("textures/entity/dusk_sovereign.png");

	private ModRenderers() {
	}

	public static void register(ClientRegistrar registrar) {
		registrar.renderer(ModEntities.GLIMMERHEN, GlimmerhenRenderer::new);
		registrar.renderer(ModEntities.GLOOMHORN, GloomhornRenderer::new);
		registrar.renderer(ModEntities.SHADE, ShadeRenderer::new);
		registrar.renderer(ModEntities.DUSK_SOVEREIGN, SovereignRenderer::new);
	}

	private static final class GlimmerhenRenderer extends MobRenderer<GlimmerhenEntity, ChickenRenderState, ChickenModel> {

		private GlimmerhenRenderer(EntityRendererProvider.Context context) {
			super(context, new AdultChickenModel(context.bakeLayer(ModelLayers.CHICKEN)), 0.3F);
		}

		@Override
		public ChickenRenderState createRenderState() {
			return new ChickenRenderState();
		}

		@Override
		public Identifier getTextureLocation(ChickenRenderState state) {
			return GLIMMERHEN;
		}
	}

	private static final class GloomhornRenderer extends MobRenderer<GloomhornEntity, CowRenderState, CowModel> {

		private GloomhornRenderer(EntityRendererProvider.Context context) {
			super(context, new CowModel(context.bakeLayer(ModelLayers.COW)), 0.7F);
		}

		@Override
		public CowRenderState createRenderState() {
			return new CowRenderState();
		}

		@Override
		public Identifier getTextureLocation(CowRenderState state) {
			return GLOOMHORN;
		}
	}

	private static final class ShadeRenderer extends HumanoidMobRenderer<ShadeEntity, ZombieRenderState, ZombieModel<ZombieRenderState>> {

		private ShadeRenderer(EntityRendererProvider.Context context) {
			super(context, new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)),
					new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE_BABY)), 0.5F);
		}

		@Override
		public ZombieRenderState createRenderState() {
			return new ZombieRenderState();
		}

		@Override
		public Identifier getTextureLocation(ZombieRenderState state) {
			return SHADE;
		}
	}

	private static final class SovereignRenderer extends HumanoidMobRenderer<DuskSovereignEntity, ZombieRenderState, ZombieModel<ZombieRenderState>> {

		private SovereignRenderer(EntityRendererProvider.Context context) {
			super(context, new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)),
					new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE_BABY)), 1.0F);
		}

		@Override
		public ZombieRenderState createRenderState() {
			return new ZombieRenderState();
		}

		@Override
		protected void scale(ZombieRenderState state, PoseStack poseStack) {
			poseStack.scale(1.9F, 1.9F, 1.9F);
		}

		@Override
		public Identifier getTextureLocation(ZombieRenderState state) {
			return SOVEREIGN;
		}
	}
}
