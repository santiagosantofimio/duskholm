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
import dev.santiagosantofimio.duskholm.entity.MireLurkerEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public final class MireLurkerModel extends EntityModel<MireLurkerEntity> {

	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart stalk;
	private final ModelPart stalkTip;
	private final ModelPart leftLeg0;
	private final ModelPart rightLeg0;
	private final ModelPart leftLeg1;
	private final ModelPart rightLeg1;

	public MireLurkerModel() {
		Map<String, ModelPart> parts = new HashMap<>();
		this.root = createLayer().bake(this, parts);
		this.body = parts.get("body");
		this.head = parts.get("head");
		this.jaw = parts.get("jaw");
		this.stalk = parts.get("stalk");
		this.stalkTip = parts.get("stalkTip");
		this.leftLeg0 = parts.get("leftLeg0");
		this.rightLeg0 = parts.get("rightLeg0");
		this.leftLeg1 = parts.get("leftLeg1");
		this.rightLeg1 = parts.get("rightLeg1");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition bodyDefinition = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7.0F, -6.0F, -4.0F, 14.0F, 8.0F, 12.0F)
				.texOffs(50, 20).addBox(-5.0F, -8.0F, 0.0F, 10.0F, 2.0F, 7.0F),
				PartPose.offset(0.0F, 19.0F, 0.0F));
		bodyDefinition.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-8.0F, -5.0F, -8.0F, 16.0F, 4.0F, 8.0F)
				.texOffs(120, 32).addBox(-6.0F, -2.0F, -8.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(124, 32).addBox(-3.0F, -2.0F, -8.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(0, 40).addBox(2.0F, -2.0F, -8.0F, 1.0F, 2.0F, 1.0F)
				.texOffs(4, 40).addBox(5.0F, -2.0F, -8.0F, 1.0F, 2.0F, 1.0F),
				PartPose.offset(0.0F, 0.0F, -4.0F));
		bodyDefinition.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-8.0F, 0.0F, -9.0F, 16.0F, 3.0F, 9.0F),
				PartPose.offsetAndRotation(0.0F, 1.0F, -4.0F, 0.15F, 0.0F, 0.0F));
		PartDefinition stalkDefinition = bodyDefinition.addOrReplaceChild("stalk", CubeListBuilder.create()
				.texOffs(84, 20).addBox(0.0F, -8.0F, 0.0F, 1.0F, 8.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.5F, 0.0F, 0.0F));
		PartDefinition stalkTipDefinition = stalkDefinition.addOrReplaceChild("stalkTip", CubeListBuilder.create()
				.texOffs(32, 32).addBox(0.0F, -6.0F, 0.0F, 1.0F, 6.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.9F, 0.0F, 0.0F));
		stalkTipDefinition.addOrReplaceChild("bulb", CubeListBuilder.create()
				.texOffs(108, 32).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		root.addOrReplaceChild("leftLeg0", CubeListBuilder.create()
				.texOffs(36, 32).addBox(0.0F, -2.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(88, 20).addBox(3.0F, 1.0F, -3.0F, 3.0F, 3.0F, 5.0F),
				PartPose.offset(6.0F, 20.0F, -4.0F));
		root.addOrReplaceChild("rightLeg0", CubeListBuilder.create()
				.texOffs(54, 32).addBox(-5.0F, -2.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(104, 20).addBox(-6.0F, 1.0F, -3.0F, 3.0F, 3.0F, 5.0F),
				PartPose.offset(-6.0F, 20.0F, -4.0F));
		root.addOrReplaceChild("leftLeg1", CubeListBuilder.create()
				.texOffs(72, 32).addBox(0.0F, -2.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(0, 32).addBox(3.0F, 1.0F, -3.0F, 3.0F, 3.0F, 5.0F),
				PartPose.offset(6.0F, 20.0F, 5.0F));
		root.addOrReplaceChild("rightLeg1", CubeListBuilder.create()
				.texOffs(90, 32).addBox(-5.0F, -2.0F, -2.0F, 5.0F, 3.0F, 4.0F)
				.texOffs(16, 32).addBox(-6.0F, 1.0F, -3.0F, 3.0F, 3.0F, 5.0F),
				PartPose.offset(-6.0F, 20.0F, 5.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int light, int overlay, float red,
			float green, float blue, float alpha) {
		root.render(poseStack, buffer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(MireLurkerEntity entity, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
		float look = headYaw * ((float) Math.PI / 180.0F);
		float tilt = headPitch * ((float) Math.PI / 180.0F);
		head.xRot = -0.12F - Mth.abs(Mth.sin(age * 0.06F)) * 0.18F - attackTime * 1.1F;
		head.yRot = look * 0.4F;
		jaw.xRot = 0.15F + Mth.abs(Mth.sin(age * 0.06F)) * 0.1F + attackTime * 0.4F;
		stalk.zRot = Mth.sin(age * 0.07F) * 0.15F;
		stalkTip.xRot = 0.9F + Mth.sin(age * 0.11F) * 0.18F;
		leftLeg0.xRot = Mth.cos(limbSwing * 0.8F + 0.0F) * limbAmount;
		rightLeg0.xRot = Mth.cos(limbSwing * 0.8F + 3.14F) * limbAmount;
		leftLeg1.xRot = Mth.cos(limbSwing * 0.8F + 3.14F) * limbAmount;
		rightLeg1.xRot = Mth.cos(limbSwing * 0.8F + 6.28F) * limbAmount;
	}
}
