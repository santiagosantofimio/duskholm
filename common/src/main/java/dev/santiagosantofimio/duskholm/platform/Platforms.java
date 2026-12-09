package dev.santiagosantofimio.duskholm.platform;

public final class Platforms {

	private static Platform current;

	private Platforms() {
	}

	public static void set(Platform platform) {
		current = platform;
	}

	public static Platform get() {
		if (current == null) {
			throw new IllegalStateException("Platform not initialised");
		}
		return current;
	}
}
