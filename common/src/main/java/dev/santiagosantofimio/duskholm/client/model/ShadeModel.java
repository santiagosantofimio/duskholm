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

public final class ShadeModel extends EntityModel<CreatureState> {

	private final ModelPart torso;
	private final ModelPart leftArm;
	private final ModelPart rightArm;
	private final ModelPart head;
	private final ModelPart tatter0;
	private final ModelPart tatter1;
	private final ModelPart tatter2;
	private final ModelPart tatter3;
	private final ModelPart tatter4;
	private final ModelPart shard0;
	private final ModelPart shard1;
	private final ModelPart shard2;

	public ShadeModel() {
		super(createLayer().bakeRoot());
		ModelPart root = root();
		this.torso = root.getChild("torso");
		this.leftArm = torso.getChild("leftArm");
		this.rightArm = torso.getChild("rightArm");
		this.head = torso.getChild("head");
		this.tatter0 = root.getChild("tatter0");
		this.tatter1 = root.getChild("tatter1");
		this.tatter2 = root.getChild("tatter2");
		this.tatter3 = root.getChild("tatter3");
		this.tatter4 = root.getChild("tatter4");
		this.shard0 = root.getChild("shard0");
		this.shard1 = root.getChild("shard1");
		this.shard2 = root.getChild("shard2");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition torsoDefinition = root.addOrReplaceChild("torso", CubeListBuilder.create()
				.texOffs(72, 0).addBox(-5.0F, -3.0F, -3.0F, 10.0F, 8.0F, 6.0F)
				.texOffs(62, 17).addBox(-3.0F, 5.0F, -2.0F, 6.0F, 7.0F, 4.0F),
				PartPose.offset(0.0F, 2.0F, 0.0F));
		PartDefinition leftArmDefinition = torsoDefinition.addOrReplaceChild("leftArm", CubeListBuilder.create()
				.texOffs(112, 0).addBox(0.0F, -1.0F, -1.0F, 2.0F, 10.0F, 2.0F),
				PartPose.offsetAndRotation(5.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.35F));
		PartDefinition leftForearmDefinition = leftArmDefinition.addOrReplaceChild("leftForearm", CubeListBuilder.create()
				.texOffs(120, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F),
				PartPose.offsetAndRotation(1.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
		leftForearmDefinition.addOrReplaceChild("leftHand", CubeListBuilder.create()
				.texOffs(16, 29).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F)
				.texOffs(20, 29).addBox(1.0F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F),
				PartPose.offset(0.0F, 10.0F, 0.0F));
		PartDefinition rightArmDefinition = torsoDefinition.addOrReplaceChild("rightArm", CubeListBuilder.create()
				.texOffs(0, 17).addBox(-2.0F, -1.0F, -1.0F, 2.0F, 10.0F, 2.0F),
				PartPose.offsetAndRotation(-5.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.35F));
		PartDefinition rightForearmDefinition = rightArmDefinition.addOrReplaceChild("rightForearm", CubeListBuilder.create()
				.texOffs(8, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F),
				PartPose.offsetAndRotation(-1.0F, 9.0F, 0.0F, -0.7F, 0.0F, 0.0F));
		rightForearmDefinition.addOrReplaceChild("rightHand", CubeListBuilder.create()
				.texOffs(24, 29).addBox(0.0F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F)
				.texOffs(28, 29).addBox(-2.0F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F),
				PartPose.offset(0.0F, 10.0F, 0.0F));
		torsoDefinition.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
				.texOffs(16, 17).addBox(-5.0F, -10.0F, -3.0F, 10.0F, 3.0F, 9.0F)
				.texOffs(0, 0).addBox(-5.0F, -7.0F, -4.0F, 1.0F, 8.0F, 9.0F)
				.texOffs(20, 0).addBox(4.0F, -7.0F, -4.0F, 1.0F, 8.0F, 9.0F)
				.texOffs(82, 17).addBox(-4.0F, -7.0F, 4.0F, 8.0F, 9.0F, 1.0F),
				PartPose.offset(0.0F, -3.0F, 0.0F));
		root.addOrReplaceChild("tatter0", CubeListBuilder.create()
				.texOffs(100, 17).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 9.0F, 1.0F),
				PartPose.offset(-3.0F, 12.0F, -2.0F));
		root.addOrReplaceChild("tatter1", CubeListBuilder.create()
				.texOffs(54, 17).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 11.0F, 1.0F),
				PartPose.offset(1.0F, 12.0F, -2.0F));
		root.addOrReplaceChild("tatter2", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 12.0F, 1.0F),
				PartPose.offset(-1.0F, 12.0F, 1.0F));
		root.addOrReplaceChild("tatter3", CubeListBuilder.create()
				.texOffs(108, 17).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 8.0F, 1.0F),
				PartPose.offset(3.0F, 12.0F, 1.0F));
		root.addOrReplaceChild("tatter4", CubeListBuilder.create()
				.texOffs(114, 17).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offset(-4.0F, 12.0F, 1.0F));
		root.addOrReplaceChild("shard0", CubeListBuilder.create()
				.texOffs(120, 17).addBox(9.0F, -2.0F, 0.0F, 2.0F, 4.0F, 2.0F),
				PartPose.offset(0.0F, 2.0F, 0.0F));
		root.addOrReplaceChild("shard1", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-11.0F, 3.0F, 1.0F, 2.0F, 4.0F, 2.0F),
				PartPose.offset(0.0F, 2.0F, 0.0F));
		root.addOrReplaceChild("shard2", CubeListBuilder.create()
				.texOffs(8, 29).addBox(1.0F, 6.0F, 9.0F, 2.0F, 4.0F, 2.0F),
				PartPose.offset(0.0F, 2.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	@Override
	public void setupAnim(CreatureState state) {
		super.setupAnim(state);
		float limbAmount = state.walkAnimationSpeed;
		float age = state.ageInTicks;
		float headYaw = state.yRot;
		float headPitch = state.xRot;
		float look = headYaw * Mth.DEG_TO_RAD;
		float tilt = headPitch * Mth.DEG_TO_RAD;
		torso.y = 2.0F + Mth.sin(age * 0.09F) * 1.2F;
		torso.xRot = limbAmount * 0.35F;
		leftArm.zRot = -0.35F + Mth.sin(age * 0.07F + 1) * 0.1F;
		leftArm.xRot = -0.3F - limbAmount * 0.8F + Mth.sin(age * 0.09F) * 0.1F;
		rightArm.zRot = 0.35F + Mth.sin(age * 0.07F + -1) * 0.1F;
		rightArm.xRot = -0.3F - limbAmount * 0.8F + Mth.sin(age * 0.09F) * 0.1F;
		head.yRot = look;
		head.xRot = tilt;
		tatter0.xRot = 0.2F + limbAmount * 0.9F + Mth.sin(age * 0.14F + 0.0F) * 0.18F;
		tatter1.xRot = 0.2F + limbAmount * 0.9F + Mth.sin(age * 0.14F + 1.0F) * 0.18F;
		tatter2.xRot = 0.2F + limbAmount * 0.9F + Mth.sin(age * 0.14F + 2.0F) * 0.18F;
		tatter3.xRot = 0.2F + limbAmount * 0.9F + Mth.sin(age * 0.14F + 3.0F) * 0.18F;
		tatter4.xRot = 0.2F + limbAmount * 0.9F + Mth.sin(age * 0.14F + 4.0F) * 0.18F;
		shard0.yRot = age * 0.06F + 0.0F;
		shard0.y = 2.0F + Mth.sin(age * 0.1F + 0.0F) * 2.0F;
		shard1.yRot = age * 0.06F + 2.1F;
		shard1.y = 2.0F + Mth.sin(age * 0.1F + 1.0F) * 2.0F;
		shard2.yRot = age * 0.06F + 4.2F;
		shard2.y = 2.0F + Mth.sin(age * 0.1F + 2.0F) * 2.0F;
	}
}
