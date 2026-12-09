package dev.santiagosantofimio.duskholm.world;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public final class DestinationSearch {

	public interface Probe {

		OptionalInt floorY(int x, int z);

		boolean isSafe(int x, int y, int z);
	}

	public static final class Spot {

		private final int x;
		private final int y;
		private final int z;

		public Spot(int x, int y, int z) {
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public int x() {
			return x;
		}

		public int y() {
			return y;
		}

		public int z() {
			return z;
		}

		@Override
		public boolean equals(Object other) {
			if (!(other instanceof Spot)) {
				return false;
			}
			Spot spot = (Spot) other;
			return x == spot.x && y == spot.y && z == spot.z;
		}

		@Override
		public int hashCode() {
			return 31 * (31 * x + y) + z;
		}
	}

	private DestinationSearch() {
	}

	public static Optional<Spot> find(Probe probe, int centerX, int centerZ, int radius, int step) {
		List<int[]> offsets = new ArrayList<>();
		for (int dx = -radius; dx <= radius; dx += step) {
			for (int dz = -radius; dz <= radius; dz += step) {
				offsets.add(new int[] {dx, dz});
			}
		}
		offsets.sort(Comparator.comparingInt(offset -> offset[0] * offset[0] + offset[1] * offset[1]));
		for (int[] offset : offsets) {
			int x = centerX + offset[0];
			int z = centerZ + offset[1];
			OptionalInt floor = probe.floorY(x, z);
			if (floor.isPresent() && probe.isSafe(x, floor.getAsInt(), z)) {
				return Optional.of(new Spot(x, floor.getAsInt(), z));
			}
		}
		return Optional.empty();
	}
}
