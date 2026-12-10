package dev.santiagosantofimio.duskholm.client.model;

import dev.santiagosantofimio.duskholm.entity.DuskRayEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public final class DuskRayModel extends HierarchicalModel<DuskRayEntity> {

	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart leftWing;
	private final ModelPart leftWingTip;
	private final ModelPart rightWing;
	private final ModelPart rightWingTip;
	private final ModelPart tail;
	private final ModelPart tailEnd;

	public DuskRayModel() {
		this.root = createLayer().bakeRoot();
		this.body = root.getChild("body");
		this.leftWing = body.getChild("leftWing");
		this.leftWingTip = leftWing.getChild("leftWingTip");
		this.rightWing = body.getChild("rightWing");
		this.rightWingTip = rightWing.getChild("rightWingTip");
		this.tail = body.getChild("tail");
		this.tailEnd = tail.getChild("tailEnd");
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
	public ModelPart root() {
		return root;
	}

	@Override
	public void setupAnim(DuskRayEntity entity, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
		float look = headYaw * Mth.DEG_TO_RAD;
		float tilt = headPitch * Mth.DEG_TO_RAD;
		body.y = 19.0F - Mth.sin(age * 0.12F) * 1.5F;
		leftWing.zRot = Mth.sin(age * 0.12F) * 0.3F;
		leftWingTip.zRot = Mth.sin(age * 0.12F - 0.9F) * 0.4F;
		rightWing.zRot = Mth.sin(age * 0.12F) * -0.3F;
		rightWingTip.zRot = Mth.sin(age * 0.12F - 0.9F) * -0.4F;
		tail.xRot = Mth.sin(age * 0.12F - 1.2F) * 0.2F;
		tailEnd.xRot = Mth.sin(age * 0.12F - 2.0F) * 0.3F;
	}
}
