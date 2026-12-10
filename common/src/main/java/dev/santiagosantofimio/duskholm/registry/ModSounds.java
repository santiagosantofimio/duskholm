package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.function.Supplier;
import net.minecraft.sounds.SoundEvent;

public final class ModSounds {

	public static Supplier<SoundEvent> PILLAR_CHARGE;
	public static Supplier<SoundEvent> ALTAR_TRAVEL;
	public static Supplier<SoundEvent> GEYSER_BURST;
	public static Voice GLOOMHORN;
	public static Voice GLIMMERHEN;
	public static Voice SHADE;
	public static Voice SOVEREIGN;
	public static Voice MIRE_LURKER;
	public static Voice MIRE_MATRIARCH;

	private ModSounds() {
	}

	public record Voice(Supplier<SoundEvent> ambient, Supplier<SoundEvent> hurt, Supplier<SoundEvent> death) {
	}

	private static Supplier<SoundEvent> sound(String name) {
		return Platforms.get().registerSound(name);
	}

	private static Voice voice(String name) {
		return new Voice(sound(name + "_ambient"), sound(name + "_hurt"), sound(name + "_death"));
	}

	public static void register() {
		PILLAR_CHARGE = sound("pillar_charge");
		ALTAR_TRAVEL = sound("altar_travel");
		GEYSER_BURST = sound("geyser_burst");
		GLOOMHORN = voice("gloomhorn");
		GLIMMERHEN = voice("glimmerhen");
		SHADE = voice("shade");
		SOVEREIGN = voice("sovereign");
		MIRE_LURKER = voice("mire_lurker");
		MIRE_MATRIARCH = voice("mire_matriarch");
	}
}
