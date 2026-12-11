package dev.santiagosantofimio.duskholm.world.feature;

import dev.santiagosantofimio.duskholm.world.GeyserLaunch;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public final class StructureTemplateFeature extends Feature<StructureTemplateFeature.Config> {

	private static final int MIN_SURFACE = GeyserLaunch.ISLANDS_BOTTOM;

	public record Config(ResourceLocation template, int yOffset) implements FeatureConfiguration {

		public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				ResourceLocation.CODEC.fieldOf("template").forGetter(Config::template),
				Codec.INT.fieldOf("y_offset").forGetter(Config::yOffset)).apply(instance, Config::new));
	}

	public StructureTemplateFeature() {
		super(Config.CODEC);
	}

	@Override
	public boolean place(FeaturePlaceContext<Config> context) {
		WorldGenLevel level = context.level();
		Config config = context.config();
		StructureTemplate template = level.getLevel().getStructureManager().get(config.template()).orElse(null);
		if (template == null) {
			return false;
		}
		int originX = context.origin().getX() & ~15;
		int originZ = context.origin().getZ() & ~15;
		if (!level.getChunk(originX >> 4, originZ >> 4).getBlockEntitiesPos().isEmpty()) {
			return false;
		}
		int centerX = originX + template.getSize().getX() / 2;
		int centerZ = originZ + template.getSize().getZ() / 2;
		int surface = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, centerX, centerZ);
		if (surface < MIN_SURFACE) {
			return false;
		}
		BlockPos pos = new BlockPos(originX, surface + config.yOffset(), originZ);
		return template.placeInWorld(level, pos, pos, new StructurePlaceSettings(), context.random(), 2);
	}
}
