package dev.santiagosantofimio.duskholm.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public final class TemplateConfig implements FeatureConfiguration {

	public static final Codec<TemplateConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.STRING.fieldOf("template").forGetter(config -> config.template),
			Codec.INT.fieldOf("max_slope").orElse(4).forGetter(config -> config.maxSlope),
			Codec.INT.fieldOf("spacing").forGetter(config -> config.spacing),
			Codec.INT.fieldOf("separation").forGetter(config -> config.separation),
			Codec.INT.fieldOf("salt").forGetter(config -> config.salt))
			.apply(instance, TemplateConfig::new));

	public final String template;
	public final int maxSlope;

	public final int spacing;
	public final int separation;
	public final int salt;

	public TemplateConfig(String template, int maxSlope, int spacing, int separation, int salt) {
		this.spacing = spacing;
		this.separation = separation;
		this.salt = salt;
		this.template = template;
		this.maxSlope = maxSlope;
	}
}
