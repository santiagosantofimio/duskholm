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

public final class MireMatriarchModel extends EntityModel<CreatureState> {

	private final ModelPart body;
	private final ModelPart sac0;
	private final ModelPart sac1;
	private final ModelPart sac2;
	private final ModelPart sac3;
	private final ModelPart sac4;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart leftLeg0;
	private final ModelPart rightLeg0;
	private final ModelPart leftLeg1;
	private final ModelPart rightLeg1;

	public MireMatriarchModel() {
		super(createLayer().bakeRoot());
		ModelPart root = root();
		this.body = root.getChild("body");
		this.sac0 = body.getChild("sac0");
		this.sac1 = body.getChild("sac1");
		this.sac2 = body.getChild("sac2");
		this.sac3 = body.getChild("sac3");
		this.sac4 = body.getChild("sac4");
		this.head = body.getChild("head");
		this.jaw = body.getChild("jaw");
		this.leftLeg0 = root.getChild("leftLeg0");
		this.rightLeg0 = root.getChild("rightLeg0");
		this.leftLeg1 = root.getChild("leftLeg1");
		this.rightLeg1 = root.getChild("rightLeg1");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition bodyDefinition = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-11.0F, -8.0F, -9.0F, 22.0F, 13.0F, 22.0F)
				.texOffs(88, 0).addBox(-8.0F, 5.0F, -7.0F, 16.0F, 4.0F, 17.0F),
				PartPose.offset(0.0F, 11.0F, 0.0F));
		bodyDefinition.addOrReplaceChild("sac0", CubeListBuilder.create()
				.texOffs(228, 35).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F),
				PartPose.offsetAndRotation(-6.0F, -8.0F, -1.0F, -0.1F, 0.0F, -0.2F));
		bodyDefinition.addOrReplaceChild("sac1", CubeListBuilder.create()
				.texOffs(64, 35).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
				PartPose.offsetAndRotation(4.0F, -9.0F, 3.0F, 0.1F, 0.4F, 0.15F));
		bodyDefinition.addOrReplaceChild("sac2", CubeListBuilder.create()
				.texOffs(96, 35).addBox(-4.0F, -7.0F, -4.0F, 7.0F, 7.0F, 7.0F),
				PartPose.offsetAndRotation(-3.0F, -8.0F, 8.0F, 0.3F, 0.8F, -0.1F));
		bodyDefinition.addOrReplaceChild("sac3", CubeListBuilder.create()
				.texOffs(104, 52).addBox(-3.0F, -5.0F, -3.0F, 5.0F, 5.0F, 5.0F),
				PartPose.offsetAndRotation(7.0F, -6.0F, -5.0F, -0.2F, 1.2000000000000002F, 0.3F));
		bodyDefinition.addOrReplaceChild("sac4", CubeListBuilder.create()
				.texOffs(140, 52).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F),
				PartPose.offsetAndRotation(6.0F, -5.0F, 10.0F, 0.3F, 1.6F, 0.3F));
		PartDefinition headDefinition = bodyDefinition.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(154, 0).addBox(-10.0F, -8.0F, -11.0F, 20.0F, 8.0F, 11.0F)
				.texOffs(228, 52).addBox(-8.0F, -3.0F, -11.0F, 2.0F, 3.0F, 1.0F)
				.texOffs(234, 52).addBox(-4.0F, -3.0F, -11.0F, 2.0F, 3.0F, 1.0F)
				.texOffs(240, 52).addBox(2.0F, -3.0F, -11.0F, 2.0F, 3.0F, 1.0F)
				.texOffs(246, 52).addBox(6.0F, -3.0F, -11.0F, 2.0F, 3.0F, 1.0F),
				PartPose.offset(0.0F, -1.0F, -9.0F));
		headDefinition.addOrReplaceChild("root0", CubeListBuilder.create()
				.texOffs(124, 52).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(252, 52).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 3.0F, 1.0F),
				PartPose.offsetAndRotation(-7.0F, -8.0F, -5.0F, -0.2F, 0.0F, -0.55F));
		headDefinition.addOrReplaceChild("root1", CubeListBuilder.create()
				.texOffs(132, 52).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F)
				.texOffs(0, 64).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 3.0F, 1.0F),
				PartPose.offsetAndRotation(7.0F, -8.0F, -5.0F, -0.2F, 0.0F, 0.55F));
		headDefinition.addOrReplaceChild("root2", CubeListBuilder.create()
				.texOffs(88, 52).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F)
				.texOffs(4, 64).addBox(-1.0F, -12.0F, -1.0F, 1.0F, 3.0F, 1.0F),
				PartPose.offsetAndRotation(-3.0F, -8.0F, -6.0F, -0.35F, 0.0F, -0.2F));
		headDefinition.addOrReplaceChild("root3", CubeListBuilder.create()
				.texOffs(96, 52).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F)
				.texOffs(8, 64).addBox(-1.0F, -12.0F, -1.0F, 1.0F, 3.0F, 1.0F),
				PartPose.offsetAndRotation(3.0F, -8.0F, -6.0F, -0.35F, 0.0F, 0.2F));
		headDefinition.addOrReplaceChild("root4", CubeListBuilder.create()
				.texOffs(156, 52).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F)
				.texOffs(12, 64).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F),
				PartPose.offsetAndRotation(0.0F, -8.0F, -3.0F, 0.2F, 0.0F, 0.0F));
		bodyDefinition.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-10.0F, 0.0F, -12.0F, 20.0F, 5.0F, 12.0F),
				PartPose.offsetAndRotation(0.0F, 1.0F, -9.0F, 0.2F, 0.0F, 0.0F));
		root.addOrReplaceChild("leftLeg0", CubeListBuilder.create()
				.texOffs(124, 35).addBox(-1.0F, -3.0F, -3.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(0, 52).addBox(2.0F, 4.0F, -3.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(164, 52).addBox(2.0F, 8.0F, -6.0F, 5.0F, 2.0F, 3.0F),
				PartPose.offset(9.0F, 14.0F, -7.0F));
		root.addOrReplaceChild("rightLeg0", CubeListBuilder.create()
				.texOffs(150, 35).addBox(-6.0F, -3.0F, -3.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(22, 52).addBox(-7.0F, 4.0F, -3.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(180, 52).addBox(-7.0F, 8.0F, -6.0F, 5.0F, 2.0F, 3.0F),
				PartPose.offset(-9.0F, 14.0F, -7.0F));
		root.addOrReplaceChild("leftLeg1", CubeListBuilder.create()
				.texOffs(176, 35).addBox(-1.0F, -3.0F, -3.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(44, 52).addBox(2.0F, 4.0F, -3.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(196, 52).addBox(2.0F, 8.0F, -6.0F, 5.0F, 2.0F, 3.0F),
				PartPose.offset(10.0F, 14.0F, 7.0F));
		root.addOrReplaceChild("rightLeg1", CubeListBuilder.create()
				.texOffs(202, 35).addBox(-6.0F, -3.0F, -3.0F, 7.0F, 7.0F, 6.0F)
				.texOffs(66, 52).addBox(-7.0F, 4.0F, -3.0F, 5.0F, 6.0F, 6.0F)
				.texOffs(212, 52).addBox(-7.0F, 8.0F, -6.0F, 5.0F, 2.0F, 3.0F),
				PartPose.offset(-10.0F, 14.0F, 7.0F));
		return LayerDefinition.create(mesh, 256, 128);
	}

	@Override
	public void setupAnim(CreatureState state) {
		super.setupAnim(state);
		float limbSwing = state.walkAnimationPos;
		float limbAmount = state.walkAnimationSpeed;
		float age = state.ageInTicks;
		float attackTime = state.attackTime;
		float headYaw = state.yRot;
		float headPitch = state.xRot;
		float look = headYaw * Mth.DEG_TO_RAD;
		float tilt = headPitch * Mth.DEG_TO_RAD;
		body.y = 11.0F + Mth.sin(age * 0.07F) * 0.6F;
		sac0.y = -8.0F + Mth.sin(age * 0.09F + 0.0F) * 0.5F;
		sac1.y = -9.0F + Mth.sin(age * 0.09F + 1.7F) * 0.5F;
		sac2.y = -8.0F + Mth.sin(age * 0.09F + 3.4F) * 0.5F;
		sac3.y = -6.0F + Mth.sin(age * 0.09F + 5.1F) * 0.5F;
		sac4.y = -5.0F + Mth.sin(age * 0.09F + 6.8F) * 0.5F;
		head.yRot = look * 0.4F;
		head.xRot = tilt * 0.4F - attackTime * 0.9F;
		jaw.xRot = 0.2F + Mth.abs(Mth.sin(age * 0.05F)) * 0.14F + attackTime * 0.5F;
		leftLeg0.xRot = Mth.cos(limbSwing * 0.5F + 0.0F) * 0.7F * limbAmount;
		rightLeg0.xRot = Mth.cos(limbSwing * 0.5F + 3.14F) * 0.7F * limbAmount;
		leftLeg1.xRot = Mth.cos(limbSwing * 0.5F + 3.14F) * 0.7F * limbAmount;
		rightLeg1.xRot = Mth.cos(limbSwing * 0.5F + 6.28F) * 0.7F * limbAmount;
	}
}
