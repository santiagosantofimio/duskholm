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
import dev.santiagosantofimio.duskholm.entity.DuskRayEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public final class DuskRayModel extends EntityModel<DuskRayEntity> {

	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart leftWing;
	private final ModelPart leftWingTip;
	private final ModelPart rightWing;
	private final ModelPart rightWingTip;
	private final ModelPart tail;
	private final ModelPart tailEnd;

	public DuskRayModel() {
		Map<String, ModelPart> parts = new HashMap<>();
		this.root = createLayer().bake(this, parts);
		this.body = parts.get("body");
		this.leftWing = parts.get("leftWing");
		this.leftWingTip = parts.get("leftWingTip");
		this.rightWing = parts.get("rightWing");
		this.rightWingTip = parts.get("rightWingTip");
		this.tail = parts.get("tail");
		this.tailEnd = parts.get("tailEnd");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition bodyDefinition = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -2.0F, -8.0F, 10.0F, 4.0F, 15.0F)
				.texOffs(40, 19).addBox(-4.0F, 2.0F, -6.0F, 8.0F, 1.0F, 11.0F),
				PartPose.offset(0.0F, 19.0F, 0.0F));
		PartDefinition leftWingDefinition = bodyDefinition.addOrReplaceChild("leftWing", CubeListBuilder.create()
				.texOffs(50, 0).addBox(0.0F, -1.0F, -6.0F, 8.0F, 2.0F, 12.0F),
				PartPose.offset(5.0F, 0.0F, 0.0F));
		leftWingDefinition.addOrReplaceChild("leftWingTip", CubeListBuilder.create()
				.texOffs(0, 33).addBox(0.0F, 0.0F, -3.0F, 8.0F, 1.0F, 8.0F),
				PartPose.offset(8.0F, 0.0F, 0.0F));
		PartDefinition rightWingDefinition = bodyDefinition.addOrReplaceChild("rightWing", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-8.0F, -1.0F, -6.0F, 8.0F, 2.0F, 12.0F),
				PartPose.offset(-5.0F, 0.0F, 0.0F));
		rightWingDefinition.addOrReplaceChild("rightWingTip", CubeListBuilder.create()
				.texOffs(32, 33).addBox(-8.0F, 0.0F, -3.0F, 8.0F, 1.0F, 8.0F),
				PartPose.offset(-8.0F, 0.0F, 0.0F));
		bodyDefinition.addOrReplaceChild("leftFin", CubeListBuilder.create()
				.texOffs(64, 33).addBox(0.0F, -1.0F, -5.0F, 2.0F, 2.0F, 5.0F),
				PartPose.offsetAndRotation(3.0F, 0.0F, -8.0F, 0.0F, -0.25F, 0.0F));
		bodyDefinition.addOrReplaceChild("rightFin", CubeListBuilder.create()
				.texOffs(78, 33).addBox(-2.0F, -1.0F, -5.0F, 2.0F, 2.0F, 5.0F),
				PartPose.offsetAndRotation(-3.0F, 0.0F, -8.0F, 0.0F, 0.25F, 0.0F));
		PartDefinition tailDefinition = bodyDefinition.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(78, 19).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 9.0F),
				PartPose.offset(0.0F, 0.0F, 7.0F));
		PartDefinition tailEndDefinition = tailDefinition.addOrReplaceChild("tailEnd", CubeListBuilder.create()
				.texOffs(100, 19).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 10.0F),
				PartPose.offset(0.0F, 0.0F, 9.0F));
		tailEndDefinition.addOrReplaceChild("sting", CubeListBuilder.create()
				.texOffs(92, 33).addBox(-2.0F, -1.0F, 0.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offset(0.0F, 0.0F, 10.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int light, int overlay, float red,
			float green, float blue, float alpha) {
		root.render(poseStack, buffer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(DuskRayEntity entity, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
		float look = headYaw * ((float) Math.PI / 180.0F);
		float tilt = headPitch * ((float) Math.PI / 180.0F);
		body.y = 19.0F - Mth.sin(age * 0.12F) * 1.5F;
		leftWing.zRot = Mth.sin(age * 0.12F) * 0.3F;
		leftWingTip.zRot = Mth.sin(age * 0.12F - 0.9F) * 0.4F;
		rightWing.zRot = Mth.sin(age * 0.12F) * -0.3F;
		rightWingTip.zRot = Mth.sin(age * 0.12F - 0.9F) * -0.4F;
		tail.xRot = Mth.sin(age * 0.12F - 1.2F) * 0.2F;
		tailEnd.xRot = Mth.sin(age * 0.12F - 2.0F) * 0.3F;
	}
}
