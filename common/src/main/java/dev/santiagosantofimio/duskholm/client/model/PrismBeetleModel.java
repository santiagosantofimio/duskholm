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

public final class PrismBeetleModel extends EntityModel<CreatureState> {

	private final ModelPart head;
	private final ModelPart leftLeg0;
	private final ModelPart leftLeg1;
	private final ModelPart leftLeg2;
	private final ModelPart rightLeg0;
	private final ModelPart rightLeg1;
	private final ModelPart rightLeg2;

	public PrismBeetleModel() {
		super(createLayer().bakeRoot());
		ModelPart root = root();
		this.head = root.getChild("head");
		this.leftLeg0 = root.getChild("leftLeg0");
		this.leftLeg1 = root.getChild("leftLeg1");
		this.leftLeg2 = root.getChild("leftLeg2");
		this.rightLeg0 = root.getChild("rightLeg0");
		this.rightLeg1 = root.getChild("rightLeg1");
		this.rightLeg2 = root.getChild("rightLeg2");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition shellDefinition = root.addOrReplaceChild("shell", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0F, -7.0F, -6.0F, 12.0F, 7.0F, 13.0F)
				.texOffs(88, 0).addBox(-5.0F, -9.0F, -4.0F, 10.0F, 2.0F, 10.0F)
				.texOffs(50, 0).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 2.0F, 11.0F),
				PartPose.offset(0.0F, 19.0F, 1.0F));
		shellDefinition.addOrReplaceChild("shard0", CubeListBuilder.create()
				.texOffs(26, 20).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F),
				PartPose.offsetAndRotation(0.0F, -9.0F, -1.0F, -0.2F, 0.0F, 0.1F));
		shellDefinition.addOrReplaceChild("shard1", CubeListBuilder.create()
				.texOffs(34, 20).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F),
				PartPose.offsetAndRotation(-3.0F, -8.0F, 3.0F, 0.3F, 0.0F, -0.4F));
		shellDefinition.addOrReplaceChild("shard2", CubeListBuilder.create()
				.texOffs(78, 20).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F),
				PartPose.offsetAndRotation(3.0F, -8.0F, 4.0F, 0.4F, 0.0F, 0.45F));
		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 5.0F, 5.0F)
				.texOffs(86, 20).addBox(-1.0F, -6.0F, -7.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(94, 20).addBox(-1.0F, -9.0F, -8.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(102, 20).addBox(-4.0F, -1.0F, -7.0F, 1.0F, 2.0F, 3.0F)
				.texOffs(110, 20).addBox(3.0F, -1.0F, -7.0F, 2.0F, 2.0F, 3.0F),
				PartPose.offset(0.0F, 19.0F, -5.0F));
		root.addOrReplaceChild("leftLeg0", CubeListBuilder.create()
				.texOffs(0, 30).addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(42, 20).addBox(2.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F),
				PartPose.offset(5.0F, 20.0F, -4.0F));
		root.addOrReplaceChild("leftLeg1", CubeListBuilder.create()
				.texOffs(10, 30).addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(48, 20).addBox(2.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F),
				PartPose.offset(5.0F, 20.0F, 0.0F));
		root.addOrReplaceChild("leftLeg2", CubeListBuilder.create()
				.texOffs(20, 30).addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(54, 20).addBox(2.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F),
				PartPose.offset(5.0F, 20.0F, 4.0F));
		root.addOrReplaceChild("rightLeg0", CubeListBuilder.create()
				.texOffs(30, 30).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(60, 20).addBox(-3.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F),
				PartPose.offset(-5.0F, 20.0F, -4.0F));
		root.addOrReplaceChild("rightLeg1", CubeListBuilder.create()
				.texOffs(40, 30).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(66, 20).addBox(-3.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F),
				PartPose.offset(-5.0F, 20.0F, 0.0F));
		root.addOrReplaceChild("rightLeg2", CubeListBuilder.create()
				.texOffs(50, 30).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F)
				.texOffs(72, 20).addBox(-3.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F),
				PartPose.offset(-5.0F, 20.0F, 4.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	@Override
	public void setupAnim(CreatureState state) {
		super.setupAnim(state);
		float limbSwing = state.walkAnimationPos;
		float limbAmount = state.walkAnimationSpeed;
		float headYaw = state.yRot;
		float headPitch = state.xRot;
		float look = headYaw * Mth.DEG_TO_RAD;
		float tilt = headPitch * Mth.DEG_TO_RAD;
		head.yRot = look * 0.5F;
		head.xRot = tilt * 0.4F;
		leftLeg0.yRot = Mth.cos(limbSwing * 1.1F + 3.14F) * 0.6F * limbAmount * 1;
		leftLeg1.yRot = Mth.cos(limbSwing * 1.1F) * 0.6F * limbAmount * 1;
		leftLeg2.yRot = Mth.cos(limbSwing * 1.1F + 3.14F) * 0.6F * limbAmount * 1;
		rightLeg0.yRot = Mth.cos(limbSwing * 1.1F) * 0.6F * limbAmount * -1;
		rightLeg1.yRot = Mth.cos(limbSwing * 1.1F + 3.14F) * 0.6F * limbAmount * -1;
		rightLeg2.yRot = Mth.cos(limbSwing * 1.1F) * 0.6F * limbAmount * -1;
	}
}
