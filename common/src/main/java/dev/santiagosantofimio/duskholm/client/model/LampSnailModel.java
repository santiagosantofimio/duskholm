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

public final class LampSnailModel extends EntityModel<CreatureState> {

	private final ModelPart foot;
	private final ModelPart head;
	private final ModelPart leftStalk;
	private final ModelPart rightStalk;
	private final ModelPart shell;

	public LampSnailModel() {
		super(createLayer().bakeRoot());
		ModelPart root = root();
		this.foot = root.getChild("foot");
		this.head = root.getChild("head");
		this.leftStalk = head.getChild("leftStalk");
		this.rightStalk = head.getChild("rightStalk");
		this.shell = root.getChild("shell");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("foot", CubeListBuilder.create()
				.texOffs(42, 0).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 3.0F, 15.0F)
				.texOffs(80, 23).addBox(-2.0F, 1.0F, 8.0F, 4.0F, 2.0F, 3.0F),
				PartPose.offset(0.0F, 21.0F, 0.0F));
		PartDefinition headDefinition = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-3.0F, -5.0F, -4.0F, 6.0F, 6.0F, 5.0F),
				PartPose.offset(0.0F, 21.0F, -6.0F));
		headDefinition.addOrReplaceChild("leftStalk", CubeListBuilder.create()
				.texOffs(48, 23).addBox(0.0F, -6.0F, 0.0F, 1.0F, 6.0F, 1.0F)
				.texOffs(56, 23).addBox(-1.0F, -8.0F, -1.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offsetAndRotation(2.0F, -4.0F, -1.0F, 0.2F, 0.0F, 0.3F));
		headDefinition.addOrReplaceChild("rightStalk", CubeListBuilder.create()
				.texOffs(52, 23).addBox(-1.0F, -6.0F, 0.0F, 1.0F, 6.0F, 1.0F)
				.texOffs(68, 23).addBox(-2.0F, -8.0F, -1.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offsetAndRotation(-2.0F, -4.0F, -1.0F, 0.2F, 0.0F, -0.3F));
		root.addOrReplaceChild("shell", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -12.0F, -5.0F, 10.0F, 12.0F, 11.0F)
				.texOffs(88, 0).addBox(-6.0F, -10.0F, -3.0F, 12.0F, 8.0F, 7.0F)
				.texOffs(22, 23).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 2.0F, 7.0F),
				PartPose.offsetAndRotation(0.0F, 21.0F, 2.0F, -0.12F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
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
		foot.z = Mth.sin(limbSwing * 0.9F) * limbAmount;
		head.yRot = look * 0.4F;
		leftStalk.zRot = 0.3F + Mth.sin(age * 0.07F + 1) * 0.12F;
		rightStalk.zRot = -0.3F + Mth.sin(age * 0.07F + -1) * 0.12F;
		shell.zRot = Mth.sin(limbSwing * 0.9F) * 0.05F * limbAmount;
	}
}
