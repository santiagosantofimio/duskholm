package dev.santiagosantofimio.duskholm.client.model;

import dev.santiagosantofimio.duskholm.entity.MarshWispEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public final class MarshWispModel extends HierarchicalModel<MarshWispEntity> {

	private final ModelPart root;
	private final ModelPart core;
	private final ModelPart ribbon0;
	private final ModelPart ribbon1;
	private final ModelPart ribbon2;
	private final ModelPart mote0;
	private final ModelPart mote1;
	private final ModelPart mote2;

	public MarshWispModel() {
		this.root = createLayer().bakeRoot();
		this.core = root.getChild("core");
		this.ribbon0 = core.getChild("ribbon0");
		this.ribbon1 = core.getChild("ribbon1");
		this.ribbon2 = core.getChild("ribbon2");
		this.mote0 = core.getChild("mote0");
		this.mote1 = core.getChild("mote1");
		this.mote2 = core.getChild("mote2");
	}

	private static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition coreDefinition = root.addOrReplaceChild("core", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(12, 12).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 3.0F, 4.0F)
				.texOffs(28, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 3.0F, 2.0F)
				.texOffs(30, 0).addBox(-4.0F, 2.0F, -4.0F, 8.0F, 2.0F, 8.0F),
				PartPose.offset(0.0F, 16.0F, 0.0F));
		coreDefinition.addOrReplaceChild("ribbon0", CubeListBuilder.create()
				.texOffs(6, 12).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 7.0F, 1.0F),
				PartPose.offset(-2.0F, 3.0F, -1.0F));
		coreDefinition.addOrReplaceChild("ribbon1", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 9.0F, 1.0F),
				PartPose.offset(2.0F, 3.0F, -1.0F));
		coreDefinition.addOrReplaceChild("ribbon2", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 11.0F, 1.0F),
				PartPose.offset(0.0F, 3.0F, 2.0F));
		coreDefinition.addOrReplaceChild("mote0", CubeListBuilder.create()
				.texOffs(36, 12).addBox(6.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		coreDefinition.addOrReplaceChild("mote1", CubeListBuilder.create()
				.texOffs(44, 12).addBox(6.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		coreDefinition.addOrReplaceChild("mote2", CubeListBuilder.create()
				.texOffs(52, 12).addBox(6.0F, 3.0F, -1.0F, 2.0F, 2.0F, 2.0F),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 32);
	}

	@Override
	public ModelPart root() {
		return root;
	}

	@Override
	public void setupAnim(MarshWispEntity entity, float limbSwing, float limbAmount, float age, float headYaw, float headPitch) {
		float look = headYaw * Mth.DEG_TO_RAD;
		float tilt = headPitch * Mth.DEG_TO_RAD;
		core.y = 16.0F + Mth.sin(age * 0.13F) * 1.6F;
		core.yRot = look;
		ribbon0.xRot = 0.2F + Mth.sin(age * 0.14F + 0) * 0.3F;
		ribbon0.zRot = Mth.cos(age * 0.11F + 0) * 0.2F;
		ribbon1.xRot = 0.2F + Mth.sin(age * 0.14F + 2) * 0.3F;
		ribbon1.zRot = Mth.cos(age * 0.11F + 1) * 0.2F;
		ribbon2.xRot = 0.2F + Mth.sin(age * 0.14F + 4) * 0.3F;
		ribbon2.zRot = Mth.cos(age * 0.11F + 2) * 0.2F;
		mote0.yRot = age * 0.09F + 0.0F;
		mote1.yRot = age * 0.09F + 2.09F;
		mote2.yRot = age * 0.09F + 4.18F;
	}
}
