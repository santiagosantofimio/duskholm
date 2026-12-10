import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.santiagosantofimio.duskholm.entity.JumpArc;
import org.junit.jupiter.api.Test;

class JumpArcTest {

	@Test
	void fullChargeClimbsAboutTwelveBlocks() {
		double height = JumpArc.peakHeight(JumpArc.FULL_VERTICAL * JumpArc.scaleFor(100));
		assertTrue(height > 11.0 && height < 14.0, "height " + height);
	}

	@Test
	void chargeScalesTheJump() {
		assertEquals(1.0F, JumpArc.scaleFor(90));
		assertEquals(0.4F, JumpArc.scaleFor(0));
		assertTrue(JumpArc.scaleFor(45) > JumpArc.scaleFor(10));
		assertEquals(0.4F, JumpArc.scaleFor(-5));
	}
}
