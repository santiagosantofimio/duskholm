package dev.santiagosantofimio.duskholm.entity;

public final class JumpArc {

	public static final double FULL_VERTICAL = 1.55;
	public static final double FULL_FORWARD = 1.7;
	private static final double GRAVITY = 0.08;
	private static final double VERTICAL_DRAG = 0.98;
	private static final int FULL_CHARGE_POWER = 90;
	private static final float MINIMUM_SCALE = 0.4F;

	private JumpArc() {
	}

	public static float scaleFor(int chargePower) {
		if (chargePower >= FULL_CHARGE_POWER) {
			return 1.0F;
		}
		return MINIMUM_SCALE + MINIMUM_SCALE * Math.max(0, chargePower) / FULL_CHARGE_POWER;
	}

	public static double peakHeight(double verticalVelocity) {
		double height = 0.0;
		for (double velocity = verticalVelocity; velocity > 0.0; velocity = (velocity - GRAVITY) * VERTICAL_DRAG) {
			height += velocity;
		}
		return height;
	}
}
