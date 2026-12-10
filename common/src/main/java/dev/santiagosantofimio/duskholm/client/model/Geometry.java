package dev.santiagosantofimio.duskholm.client.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;

final class Geometry {

	private Geometry() {
	}

	static final class CubeListBuilder {

		private final List<float[]> cubes = new ArrayList<>();
		private int u;
		private int v;

		static CubeListBuilder create() {
			return new CubeListBuilder();
		}

		CubeListBuilder texOffs(int nextU, int nextV) {
			u = nextU;
			v = nextV;
			return this;
		}

		CubeListBuilder addBox(float x, float y, float z, float width, float height, float depth) {
			cubes.add(new float[] {u, v, x, y, z, width, height, depth});
			return this;
		}
	}

	static final class PartPose {

		private final float[] values;

		private PartPose(float... values) {
			this.values = values;
		}

		static PartPose offset(float x, float y, float z) {
			return new PartPose(x, y, z, 0.0F, 0.0F, 0.0F);
		}

		static PartPose offsetAndRotation(float x, float y, float z, float xRot, float yRot, float zRot) {
			return new PartPose(x, y, z, xRot, yRot, zRot);
		}
	}

	static final class PartDefinition {

		private final String name;
		private final CubeListBuilder cubes;
		private final PartPose pose;
		private final List<PartDefinition> children = new ArrayList<>();

		private PartDefinition(String name, CubeListBuilder cubes, PartPose pose) {
			this.name = name;
			this.cubes = cubes;
			this.pose = pose;
		}

		PartDefinition addOrReplaceChild(String childName, CubeListBuilder childCubes, PartPose childPose) {
			PartDefinition child = new PartDefinition(childName, childCubes, childPose);
			children.add(child);
			return child;
		}

		private ModelPart bake(Model model, Map<String, ModelPart> parts) {
			ModelPart part = new ModelPart(model);
			for (float[] cube : cubes.cubes) {
				part.texOffs((int) cube[0], (int) cube[1]);
				part.addBox(cube[2], cube[3], cube[4], cube[5], cube[6], cube[7]);
			}
			part.setPos(pose.values[0], pose.values[1], pose.values[2]);
			part.xRot = pose.values[3];
			part.yRot = pose.values[4];
			part.zRot = pose.values[5];
			for (PartDefinition child : children) {
				part.addChild(child.bake(model, parts));
			}
			parts.put(name, part);
			return part;
		}
	}

	static final class MeshDefinition {

		private final PartDefinition root = new PartDefinition("root", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition getRoot() {
			return root;
		}
	}

	static final class LayerDefinition {

		private final MeshDefinition mesh;
		private final int width;
		private final int height;

		private LayerDefinition(MeshDefinition mesh, int width, int height) {
			this.mesh = mesh;
			this.width = width;
			this.height = height;
		}

		static LayerDefinition create(MeshDefinition mesh, int width, int height) {
			return new LayerDefinition(mesh, width, height);
		}

		ModelPart bake(Model model, Map<String, ModelPart> parts) {
			model.texWidth = width;
			model.texHeight = height;
			return mesh.getRoot().bake(model, parts);
		}
	}
}
