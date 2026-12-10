package dev.santiagosantofimio.duskholm.client.model;

import dev.santiagosantofimio.duskholm.client.CreatureState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public final class GlimmerhenModel extends EntityModel<CreatureState> {

	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart leftAntenna;
	private final ModelPart rightAntenna;
	private final ModelPart leftWing;
	private final ModelPart rightWing;
	private final ModelPart tailMiddle;
	private final ModelPart tailLeft;
	private final ModelPart tailRight;
	private final ModelPart leftLeg;
	private final ModelPart rightLeg;

	public GlimmerhenModel() {
		super(createLayer().bakeRoot());
		ModelPart root = root();
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.leftAntenna = head.getChild("leftAntenna");
		this.rightAntenna = head.getChild("rightAntenna");
		this.leftWing = root.getChild("leftWing");
		this.rightWing = root.getChild("rightWing");
		this.tailMiddle = root.getChild("tailMiddle");
		this.tailLeft = root.getChild("tailLeft");
		this.tailRight = root.getChild("tailRight");
		this.leftLeg = root.getChild("leftLeg");
		this.rightLeg = root.getChild("rightLeg");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 9.0F)
				.texOffs(40, 17).addBox(-3.0F, 1.0F, -3.0F, 6.0F, 4.0F, 6.0F),
				PartPose.offset(0.0F, 15.0F, 0.0F));
		PartDefinition headDefinition = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(18, 17).addBox(-3.0F, -5.0F, -4.0F, 6.0F, 6.0F, 5.0F)
				.texOffs(50, 41).addBox(-1.0F, -2.0F, -7.0F, 2.0F, 2.0F, 3.0F),
				PartPose.offset(0.0F, 11.0F, -4.0F));
		PartDefinition leftAntennaDefinition = headDefinition.addOrReplaceChild("leftAntenna", CubeListBuilder.create()
				.texOffs(22, 31).addBox(0.0F, -7.0F, 0.0F, 1.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(2.0F, -4.0F, -1.0F, -0.2F, 0.0F, 0.35F));
		leftAntennaDefinition.addOrReplaceChild("leftBulb", CubeListBuilder.create()
				.texOffs(18, 41).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offset(0.0F, -7.0F, 0.0F));
		PartDefinition rightAntennaDefinition = headDefinition.addOrReplaceChild("rightAntenna", CubeListBuilder.create()
				.texOffs(26, 31).addBox(-1.0F, -7.0F, 0.0F, 1.0F, 7.0F, 1.0F),
				PartPose.offsetAndRotation(-2.0F, -4.0F, -1.0F, -0.2F, 0.0F, -0.35F));
		rightAntennaDefinition.addOrReplaceChild("rightBulb", CubeListBuilder.create()
				.texOffs(30, 41).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offset(0.0F, -7.0F, 0.0F));
		root.addOrReplaceChild("leftWing", CubeListBuilder.create()
				.texOffs(34, 0).addBox(0.0F, 0.0F, -3.0F, 1.0F, 6.0F, 8.0F),
				PartPose.offset(4.0F, 12.0F, -1.0F));
		root.addOrReplaceChild("rightWing", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 6.0F, 8.0F),
				PartPose.offset(-4.0F, 12.0F, -1.0F));
		root.addOrReplaceChild("tailMiddle", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 9.0F),
				PartPose.offsetAndRotation(0.0F, 13.0F, 5.0F, 0.5F, 0.0F, 0.0F));
		root.addOrReplaceChild("tailLeft", CubeListBuilder.create()
				.texOffs(30, 31).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 7.0F),
				PartPose.offsetAndRotation(2.0F, 13.0F, 4.0F, 0.25F, 0.45F, 0.0F));
		root.addOrReplaceChild("tailRight", CubeListBuilder.create()
				.texOffs(0, 41).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 7.0F),
				PartPose.offsetAndRotation(-2.0F, 13.0F, 4.0F, 0.25F, -0.45F, 0.0F));
		root.addOrReplaceChild("leftLeg", CubeListBuilder.create()
				.texOffs(42, 41).addBox(0.0F, 0.0F, 0.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(0, 49).addBox(-1.0F, 4.0F, -2.0F, 3.0F, 1.0F, 3.0F),
				PartPose.offset(2.0F, 19.0F, 0.0F));
		root.addOrReplaceChild("rightLeg", CubeListBuilder.create()
				.texOffs(46, 41).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 5.0F, 1.0F)
				.texOffs(12, 49).addBox(-2.0F, 4.0F, -2.0F, 3.0F, 1.0F, 3.0F),
				PartPose.offset(-2.0F, 19.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public void setupAnim(CreatureState state) {
		super.setupAnim(state);
		float limbSwing = state.walkAnimationPos;
		float limbAmount = state.walkAnimationSpeed;
		float age = state.ageInTicks;
		float headYaw = state.yRot;
		float headPitch = state.xRot;
		float look = headYaw * Mth.DEG_TO_RAD;
		float tilt = headPitch * Mth.DEG_TO_RAD;
		body.y = 15.0F + Mth.sin(age * 0.15F) * 0.6F;
		head.yRot = look;
		head.xRot = tilt;
		leftAntenna.zRot = 0.35F + Mth.sin(age * 0.12F + 1) * 0.12F;
		leftAntenna.xRot = -0.2F - limbAmount * 0.5F;
		rightAntenna.zRot = -0.35F + Mth.sin(age * 0.12F + -1) * 0.12F;
		rightAntenna.xRot = -0.2F - limbAmount * 0.5F;
		leftWing.zRot = -(Mth.sin(age * 0.35F) * 0.25F + limbAmount * 0.9F + 0.25F);
		rightWing.zRot = Mth.sin(age * 0.35F) * 0.25F + limbAmount * 0.9F + 0.25F;
		tailMiddle.xRot = 0.5F + Mth.sin(age * 0.1F) * 0.1F;
		tailLeft.yRot = 0.45F + Mth.sin(age * 0.1F + 1.0F) * 0.1F;
		tailRight.yRot = -0.45F + Mth.sin(age * 0.1F + 2.0F) * 0.1F;
		leftLeg.xRot = Mth.cos(limbSwing * 0.8F) * 1.2F * limbAmount;
		rightLeg.xRot = Mth.cos(limbSwing * 0.8F + 3.14F) * 1.2F * limbAmount;
	}
}
