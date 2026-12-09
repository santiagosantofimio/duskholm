import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.santiagosantofimio.duskholm.world.DestinationSearch;
import java.util.OptionalInt;
import java.util.function.BiPredicate;
import org.junit.jupiter.api.Test;

class DestinationSearchTest {

	private static DestinationSearch.Probe probe(BiPredicate<Integer, Integer> hasFloor, BiPredicate<Integer, Integer> safe) {
		return new DestinationSearch.Probe() {
			@Override
			public OptionalInt floorY(int x, int z) {
				return hasFloor.test(x, z) ? OptionalInt.of(64) : OptionalInt.empty();
			}

			@Override
			public boolean isSafe(int x, int y, int z) {
				return safe.test(x, z);
			}
		};
	}

	@Test
	void prefersCenterWhenSafe() {
		var spot = DestinationSearch.find(probe((x, z) -> true, (x, z) -> true), 10, 20, 32, 4);
		assertEquals(new DestinationSearch.Spot(10, 64, 20), spot.orElseThrow());
	}

	@Test
	void skipsUnsafeAndMissingColumns() {
		var spot = DestinationSearch.find(probe((x, z) -> x != 0 || z != 0, (x, z) -> x == 8 && z == 0), 0, 0, 32, 4);
		assertEquals(new DestinationSearch.Spot(8, 64, 0), spot.orElseThrow());
	}

	@Test
	void returnsNearestSafeColumn() {
		var spot = DestinationSearch.find(probe((x, z) -> true, (x, z) -> Math.abs(x) >= 12), 0, 0, 32, 4);
		assertEquals(12, Math.abs(spot.orElseThrow().x()));
	}

	@Test
	void emptyWhenNothingSafe() {
		assertTrue(DestinationSearch.find(probe((x, z) -> true, (x, z) -> false), 0, 0, 32, 4).isEmpty());
	}
}
