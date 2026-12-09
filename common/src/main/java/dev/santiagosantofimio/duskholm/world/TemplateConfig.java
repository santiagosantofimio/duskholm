package dev.santiagosantofimio.duskholm.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public final class TemplateConfig implements FeatureConfiguration {

	public static final Codec<TemplateConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.STRING.fieldOf("template").forGetter(config -> config.template),
			Codec.INT.fieldOf("max_slope").orElse(4).forGetter(config -> config.maxSlope))
			.apply(instance, TemplateConfig::new));

	public final String template;
	public final int maxSlope;

	public TemplateConfig(String template, int maxSlope) {
		this.template = template;
		this.maxSlope = maxSlope;
	}
}
