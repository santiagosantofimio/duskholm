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
import dev.santiagosantofimio.duskholm.entity.GloomhornEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public final class GloomhornModel extends EntityModel<GloomhornEntity> {

	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart beard;
	private final ModelPart tail;
	private final ModelPart leftLeg0;
	private final ModelPart rightLeg0;
	private final ModelPart leftLeg1;
	private final ModelPart rightLeg1;
	private final ModelPart leftLeg2;
	private final ModelPart rightLeg2;

	public GloomhornModel() {
		Map<String, ModelPart> parts = new HashMap<>();
		this.root = createLayer().bake(this, parts);
		this.body = parts.get("body");
		this.head = parts.get("head");
		this.beard = parts.get("beard");
		this.tail = parts.get("tail");
		this.leftLeg0 = parts.get("leftLeg0");
		this.rightLeg0 = parts.get("rightLeg0");
		this.leftLeg1 = parts.get("leftLeg1");
		this.rightLeg1 = parts.get("rightLeg1");
		this.leftLeg2 = parts.get("leftLeg2");
		this.rightLeg2 = parts.get("rightLeg2");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition bodyDefinition = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7.0F, -7.0F, -9.0F, 14.0F, 11.0F, 20.0F)
				.texOffs(0, 31).addBox(-8.0F, -9.0F, -8.0F, 16.0F, 8.0F, 9.0F),
				PartPose.offset(0.0F, 12.0F, 0.0F));
		bodyDefinition.addOrReplaceChild("crystal0", CubeListBuilder.create()
				.texOffs(0, 60).addBox(-1.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F),
				PartPose.offsetAndRotation(-3.0F, -6.0F, -4.0F, -0.2F, 0.7F, -0.3F));
		bodyDefinition.addOrReplaceChild("crystal1", CubeListBuilder.create()
				.texOffs(50, 31).addBox(-1.0F, -9.0F, -1.0F, 3.0F, 9.0F, 3.0F),
				PartPose.offsetAndRotation(3.0F, -6.0F, 0.0F, 0.1F, 0.7F, 0.25F));
		bodyDefinition.addOrReplaceChild("crystal2", CubeListBuilder.create()
				.texOffs(36, 60).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 5.0F, 3.0F),
				PartPose.offsetAndRotation(-2.0F, -5.0F, 5.0F, 0.3F, 0.7F, -0.2F));
		bodyDefinition.addOrReplaceChild("crystal3", CubeListBuilder.create()
				.texOffs(48, 60).addBox(-1.0F, -4.0F, -1.0F, 3.0F, 4.0F, 3.0F),
				PartPose.offsetAndRotation(2.0F, -4.0F, 8.0F, 0.4F, 0.7F, 0.3F));
		PartDefinition headDefinition = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-5.0F, -4.0F, -9.0F, 10.0F, 10.0F, 9.0F)
				.texOffs(60, 60).addBox(-3.0F, 2.0F, -12.0F, 6.0F, 4.0F, 3.0F)
				.texOffs(64, 48).addBox(-6.0F, -6.0F, -6.0F, 12.0F, 4.0F, 7.0F),
				PartPose.offset(0.0F, 10.0F, -10.0F));
		PartDefinition leftHornDefinition = headDefinition.addOrReplaceChild("leftHorn", CubeListBuilder.create()
				.texOffs(110, 60).addBox(0.0F, -2.0F, -2.0F, 6.0F, 3.0F, 3.0F),
				PartPose.offsetAndRotation(5.0F, -4.0F, -3.0F, 0.0F, 0.25F, -0.35F));
		PartDefinition leftHornMidDefinition = leftHornDefinition.addOrReplaceChild("leftHornMid", CubeListBuilder.create()
				.texOffs(12, 60).addBox(-1.0F, -6.0F, -2.0F, 3.0F, 6.0F, 3.0F),
				PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.35F, 0.0F, 0.25F));
		leftHornMidDefinition.addOrReplaceChild("leftHornTip", CubeListBuilder.create()
				.texOffs(78, 60).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 5.0F, 2.0F),
				PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.55F, 0.0F, -0.3F));
		PartDefinition rightHornDefinition = headDefinition.addOrReplaceChild("rightHorn", CubeListBuilder.create()
				.texOffs(0, 69).addBox(-6.0F, -2.0F, -2.0F, 6.0F, 3.0F, 3.0F),
				PartPose.offsetAndRotation(-5.0F, -4.0F, -3.0F, 0.0F, -0.25F, 0.35F));
		PartDefinition rightHornMidDefinition = rightHornDefinition.addOrReplaceChild("rightHornMid", CubeListBuilder.create()
				.texOffs(24, 60).addBox(-2.0F, -6.0F, -2.0F, 3.0F, 6.0F, 3.0F),
				PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.35F, 0.0F, -0.25F));
		rightHornMidDefinition.addOrReplaceChild("rightHornTip", CubeListBuilder.create()
				.texOffs(86, 60).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 5.0F, 2.0F),
				PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.55F, 0.0F, 0.3F));
		headDefinition.addOrReplaceChild("beard", CubeListBuilder.create()
				.texOffs(94, 60).addBox(-3.0F, 0.0F, -1.0F, 6.0F, 5.0F, 2.0F),
				PartPose.offset(0.0F, 6.0F, -6.0F));
		PartDefinition tailDefinition = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(62, 31).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 3.0F, 9.0F),
				PartPose.offsetAndRotation(0.0F, 8.0F, 11.0F, -0.5F, 0.0F, 0.0F));
		tailDefinition.addOrReplaceChild("lamp", CubeListBuilder.create()
				.texOffs(102, 48).addBox(-2.0F, -2.0F, 0.0F, 5.0F, 5.0F, 5.0F),
				PartPose.offset(0.0F, 0.0F, 9.0F));
		root.addOrReplaceChild("leftLeg0", CubeListBuilder.create()
				.texOffs(86, 31).addBox(-1.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(18, 69).addBox(-1.0F, 8.0F, -2.0F, 4.0F, 2.0F, 4.0F),
				PartPose.offset(6.0F, 14.0F, -7.0F));
		root.addOrReplaceChild("rightLeg0", CubeListBuilder.create()
				.texOffs(102, 31).addBox(-3.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(34, 69).addBox(-3.0F, 8.0F, -2.0F, 4.0F, 2.0F, 4.0F),
				PartPose.offset(-6.0F, 14.0F, -7.0F));
		root.addOrReplaceChild("leftLeg1", CubeListBuilder.create()
				.texOffs(0, 48).addBox(-1.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(50, 69).addBox(-1.0F, 8.0F, -2.0F, 4.0F, 2.0F, 4.0F),
				PartPose.offset(6.0F, 14.0F, 1.0F));
		root.addOrReplaceChild("rightLeg1", CubeListBuilder.create()
				.texOffs(16, 48).addBox(-3.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(66, 69).addBox(-3.0F, 8.0F, -2.0F, 4.0F, 2.0F, 4.0F),
				PartPose.offset(-6.0F, 14.0F, 1.0F));
		root.addOrReplaceChild("leftLeg2", CubeListBuilder.create()
				.texOffs(32, 48).addBox(-1.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(82, 69).addBox(-1.0F, 8.0F, -2.0F, 4.0F, 2.0F, 4.0F),
				PartPose.offset(6.0F, 14.0F, 9.0F));
		root.addOrReplaceChild("rightLeg2", CubeListBuilder.create()
				.texOffs(48, 48).addBox(-3.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F)
				.texOffs(98, 69).addBox(-3.0F, 8.0F, -2.0F, 4.0F, 2.0F, 4.0F),
				PartPose.offset(-6.0F, 14.0F, 9.0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int light, int overlay, float red,
			float green, float blue, float alpha) {
		root.render(poseStack, buffer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(GloomhornEntity entity, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
		float look = headYaw * ((float) Math.PI / 180.0F);
		float tilt = headPitch * ((float) Math.PI / 180.0F);
		body.y = 12.0F + Mth.sin(age * 0.08F) * 0.4F;
		head.yRot = look * 0.6F;
		head.xRot = tilt * 0.6F + Mth.sin(age * 0.05F) * 0.04F;
		beard.xRot = Mth.sin(age * 0.09F) * 0.12F + limbAmount * 0.4F;
		tail.yRot = Mth.sin(age * 0.07F) * 0.35F;
		leftLeg0.xRot = Mth.cos(limbSwing * 0.66F + 0.0F) * 0.9F * limbAmount;
		rightLeg0.xRot = Mth.cos(limbSwing * 0.66F + 3.14F) * 0.9F * limbAmount;
		leftLeg1.xRot = Mth.cos(limbSwing * 0.66F + 2.09F) * 0.9F * limbAmount;
		rightLeg1.xRot = Mth.cos(limbSwing * 0.66F + 5.23F) * 0.9F * limbAmount;
		leftLeg2.xRot = Mth.cos(limbSwing * 0.66F + 4.18F) * 0.9F * limbAmount;
		rightLeg2.xRot = Mth.cos(limbSwing * 0.66F + 7.32F) * 0.9F * limbAmount;
	}
}
