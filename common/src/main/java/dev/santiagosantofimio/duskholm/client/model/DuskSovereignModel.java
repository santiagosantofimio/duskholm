package dev.santiagosantofimio.duskholm.client.model;

import dev.santiagosantofimio.duskholm.client.model.Geometry.CubeListBuilder;
import dev.santiagosantofimio.duskholm.client.model.Geometry.LayerDefinition;
import dev.santiagosantofimio.duskholm.client.model.Geometry.MeshDefinition;
import dev.santiagosantofimio.duskholm.client.model.Geometry.PartDefinition;
import dev.santiagosantofimio.duskholm.client.model.Geometry.PartPose;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import dev.santiagosantofimio.duskholm.entity.DuskSovereignEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public final class DuskSovereignModel extends EntityModel<DuskSovereignEntity> {

	private final ModelPart root;
	private final ModelPart torso;
	private final ModelPart cape0;
	private final ModelPart cape1;
	private final ModelPart cape2;
	private final ModelPart cape3;
	private final ModelPart leftGauntlet;
	private final ModelPart rightGauntlet;
	private final ModelPart head;
	private final ModelPart halo;
	private final ModelPart orbit0;
	private final ModelPart orbit1;
	private final ModelPart orbit2;
	private final ModelPart orbit3;

	public DuskSovereignModel() {
		Map<String, ModelPart> parts = new HashMap<>();
		this.root = createLayer().bake(this, parts);
		this.torso = parts.get("torso");
		this.cape0 = parts.get("cape0");
		this.cape1 = parts.get("cape1");
		this.cape2 = parts.get("cape2");
		this.cape3 = parts.get("cape3");
		this.leftGauntlet = parts.get("leftGauntlet");
		this.rightGauntlet = parts.get("rightGauntlet");
		this.head = parts.get("head");
		this.halo = parts.get("halo");
		this.orbit0 = parts.get("orbit0");
		this.orbit1 = parts.get("orbit1");
		this.orbit2 = parts.get("orbit2");
		this.orbit3 = parts.get("orbit3");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition torsoDefinition = root.addOrReplaceChild("torso", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-9.0F, -5.0F, -4.0F, 18.0F, 11.0F, 9.0F)
				.texOffs(0, 27).addBox(-6.0F, 6.0F, -3.0F, 12.0F, 6.0F, 7.0F)
				.texOffs(78, 27).addBox(-7.0F, 12.0F, -4.0F, 14.0F, 3.0F, 9.0F)
				.texOffs(124, 27).addBox(-5.0F, 15.0F, -3.0F, 10.0F, 6.0F, 6.0F)
				.texOffs(36, 40).addBox(-3.0F, 21.0F, -2.0F, 6.0F, 4.0F, 4.0F)
				.texOffs(182, 0).addBox(-15.0F, -8.0F, -4.0F, 7.0F, 6.0F, 9.0F)
				.texOffs(214, 0).addBox(8.0F, -8.0F, -4.0F, 7.0F, 6.0F, 9.0F),
				PartPose.offset(0.0F, -1.0F, 0.0F));
		torsoDefinition.addOrReplaceChild("cape0", CubeListBuilder.create()
				.texOffs(20, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 22.0F, 1.0F),
				PartPose.offsetAndRotation(-6.0F, -3.0F, 5.0F, 0.15F, 0.0F, 0.0F));
		torsoDefinition.addOrReplaceChild("cape1", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 26.0F, 1.0F),
				PartPose.offsetAndRotation(-2.0F, -3.0F, 5.0F, 0.15F, 0.0F, 0.0F));
		torsoDefinition.addOrReplaceChild("cape2", CubeListBuilder.create()
				.texOffs(10, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 25.0F, 1.0F),
				PartPose.offsetAndRotation(2.0F, -3.0F, 5.0F, 0.15F, 0.0F, 0.0F));
		torsoDefinition.addOrReplaceChild("cape3", CubeListBuilder.create()
				.texOffs(30, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 21.0F, 1.0F),
				PartPose.offsetAndRotation(6.0F, -3.0F, 5.0F, 0.15F, 0.0F, 0.0F));
		torsoDefinition.addOrReplaceChild("leftGauntlet", CubeListBuilder.create()
				.texOffs(94, 0).addBox(-3.0F, -5.0F, -3.0F, 7.0F, 10.0F, 7.0F)
				.texOffs(156, 27).addBox(-4.0F, -7.0F, -4.0F, 9.0F, 2.0F, 9.0F)
				.texOffs(86, 40).addBox(-3.0F, 5.0F, -2.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(94, 40).addBox(1.0F, 5.0F, -2.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(134, 40).addBox(-1.0F, 5.0F, 1.0F, 2.0F, 4.0F, 2.0F),
				PartPose.offset(15.0F, 0.0F, -1.0F));
		torsoDefinition.addOrReplaceChild("rightGauntlet", CubeListBuilder.create()
				.texOffs(122, 0).addBox(-4.0F, -5.0F, -3.0F, 7.0F, 10.0F, 7.0F)
				.texOffs(192, 27).addBox(-5.0F, -7.0F, -4.0F, 9.0F, 2.0F, 9.0F)
				.texOffs(102, 40).addBox(1.0F, 5.0F, -2.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(110, 40).addBox(-3.0F, 5.0F, -2.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(142, 40).addBox(-1.0F, 5.0F, 1.0F, 2.0F, 4.0F, 2.0F),
				PartPose.offset(-15.0F, 0.0F, -1.0F));
		torsoDefinition.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(150, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(38, 27).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 3.0F, 10.0F)
				.texOffs(118, 40).addBox(-5.0F, -13.0F, -4.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(228, 27).addBox(-1.0F, -16.0F, -4.0F, 2.0F, 8.0F, 2.0F)
				.texOffs(126, 40).addBox(3.0F, -13.0F, -4.0F, 2.0F, 5.0F, 2.0F),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		PartDefinition haloDefinition = torsoDefinition.addOrReplaceChild("halo", CubeListBuilder.create(),
				PartPose.offset(0.0F, -11.0F, 6.0F));
		haloDefinition.addOrReplaceChild("ray0", CubeListBuilder.create()
				.texOffs(150, 40).addBox(-1.0F, -12.0F, 0.0F, 2.0F, 4.0F, 1.0F),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		haloDefinition.addOrReplaceChild("ray1", CubeListBuilder.create()
				.texOffs(56, 40).addBox(-1.0F, -15.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.628F));
		haloDefinition.addOrReplaceChild("ray2", CubeListBuilder.create()
				.texOffs(156, 40).addBox(-1.0F, -12.0F, 0.0F, 2.0F, 4.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.257F));
		haloDefinition.addOrReplaceChild("ray3", CubeListBuilder.create()
				.texOffs(62, 40).addBox(-1.0F, -15.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.885F));
		haloDefinition.addOrReplaceChild("ray4", CubeListBuilder.create()
				.texOffs(162, 40).addBox(-1.0F, -12.0F, 0.0F, 2.0F, 4.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.513F));
		haloDefinition.addOrReplaceChild("ray5", CubeListBuilder.create()
				.texOffs(68, 40).addBox(-1.0F, -15.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.141F));
		haloDefinition.addOrReplaceChild("ray6", CubeListBuilder.create()
				.texOffs(168, 40).addBox(-1.0F, -12.0F, 0.0F, 2.0F, 4.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.77F));
		haloDefinition.addOrReplaceChild("ray7", CubeListBuilder.create()
				.texOffs(74, 40).addBox(-1.0F, -15.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 4.398F));
		haloDefinition.addOrReplaceChild("ray8", CubeListBuilder.create()
				.texOffs(174, 40).addBox(-1.0F, -12.0F, 0.0F, 2.0F, 4.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.026F));
		haloDefinition.addOrReplaceChild("ray9", CubeListBuilder.create()
				.texOffs(80, 40).addBox(-1.0F, -15.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5.655F));
		root.addOrReplaceChild("orbit0", CubeListBuilder.create()
				.texOffs(236, 27).addBox(20.0F, 0.0F, -1.0F, 3.0F, 7.0F, 3.0F),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		root.addOrReplaceChild("orbit1", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-1.0F, 0.0F, 20.0F, 3.0F, 7.0F, 3.0F),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		root.addOrReplaceChild("orbit2", CubeListBuilder.create()
				.texOffs(12, 40).addBox(-23.0F, 0.0F, -1.0F, 3.0F, 7.0F, 3.0F),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		root.addOrReplaceChild("orbit3", CubeListBuilder.create()
				.texOffs(24, 40).addBox(-1.0F, 0.0F, -23.0F, 3.0F, 7.0F, 3.0F),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		return LayerDefinition.create(mesh, 256, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int light, int overlay, float red,
			float green, float blue, float alpha) {
		root.render(poseStack, buffer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(DuskSovereignEntity entity, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
		float look = headYaw * ((float) Math.PI / 180.0F);
		float tilt = headPitch * ((float) Math.PI / 180.0F);
		torso.y = -1.0F + Mth.sin(age * 0.06F) * 1.5F;
		cape0.xRot = 0.15F + limbAmount * 0.8F + Mth.sin(age * 0.07F + 0.0F) * 0.08F;
		cape1.xRot = 0.15F + limbAmount * 0.8F + Mth.sin(age * 0.07F + 1.0F) * 0.08F;
		cape2.xRot = 0.15F + limbAmount * 0.8F + Mth.sin(age * 0.07F + 2.0F) * 0.08F;
		cape3.xRot = 0.15F + limbAmount * 0.8F + Mth.sin(age * 0.07F + 3.0F) * 0.08F;
		leftGauntlet.y = Mth.sin(age * 0.08F + 1) * 2.0F;
		leftGauntlet.xRot = -attackTime * 1.8F + Mth.sin(age * 0.05F) * 0.12F - limbAmount * 0.3F;
		rightGauntlet.y = Mth.sin(age * 0.08F + -1) * 2.0F;
		rightGauntlet.xRot = -attackTime * 1.8F + Mth.sin(age * 0.05F) * 0.12F - limbAmount * 0.3F;
		head.yRot = look;
		head.xRot = tilt;
		halo.zRot = age * 0.015F;
		orbit0.yRot = age * 0.04F + 0.0F;
		orbit0.y = -6.0F + Mth.sin(age * 0.09F + 0.0F) * 3.0F;
		orbit1.yRot = age * 0.04F + 1.5708F;
		orbit1.y = -6.0F + Mth.sin(age * 0.09F + 1.0F) * 3.0F;
		orbit2.yRot = age * 0.04F + 3.1416F;
		orbit2.y = -6.0F + Mth.sin(age * 0.09F + 2.0F) * 3.0F;
		orbit3.yRot = age * 0.04F + 4.7124F;
		orbit3.y = -6.0F + Mth.sin(age * 0.09F + 3.0F) * 3.0F;
	}
}
