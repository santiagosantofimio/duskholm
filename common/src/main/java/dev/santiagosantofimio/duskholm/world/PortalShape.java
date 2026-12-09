package dev.santiagosantofimio.duskholm.world;

import dev.santiagosantofimio.duskholm.block.DuskPortalBlock;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;

public final class PortalShape {

	private final Direction.Axis axis;
	private final BlockPos bottomLeft;
	private final int width;
	private final int height;

	public PortalShape(Direction.Axis axis, BlockPos bottomLeft, int width, int height) {
		this.axis = axis;
		this.bottomLeft = bottomLeft;
		this.width = width;
		this.height = height;
	}


	private static final int MIN_WIDTH = 2;
	private static final int MIN_HEIGHT = 3;
	private static final int MAX_SIZE = 21;

	public static Optional<PortalShape> find(LevelReader level, BlockPos start, Direction.Axis axis) {
		Direction right = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
		Direction left = right.getOpposite();
		if (!isEmpty(level, start)) {
			return Optional.empty();
		}
		BlockPos pos = start;
		int descended = 0;
		while (descended < MAX_SIZE && isEmpty(level, pos.below())) {
			pos = pos.below();
			descended++;
		}
		if (!isFrame(level, pos.below())) {
			return Optional.empty();
		}
		int shifted = 0;
		while (shifted < MAX_SIZE && isEmpty(level, pos.relative(left)) && isFrame(level, pos.relative(left).below())) {
			pos = pos.relative(left);
			shifted++;
		}
		if (!isFrame(level, pos.relative(left))) {
			return Optional.empty();
		}
		int width = 0;
		while (width <= MAX_SIZE && isEmpty(level, pos.relative(right, width))
				&& isFrame(level, pos.relative(right, width).below())) {
			width++;
		}
		if (width < MIN_WIDTH || width > MAX_SIZE || !isFrame(level, pos.relative(right, width))) {
			return Optional.empty();
		}
		int height = 0;
		while (height <= MAX_SIZE) {
			BlockPos row = pos.above(height);
			if (!isFrame(level, row.relative(left)) || !isFrame(level, row.relative(right, width))) {
				return Optional.empty();
			}
			boolean allEmpty = true;
			boolean allFrame = true;
			for (int i = 0; i < width; i++) {
				BlockPos cell = row.relative(right, i);
				allEmpty &= isEmpty(level, cell);
				allFrame &= isFrame(level, cell);
			}
			if (allFrame) {
				break;
			}
			if (!allEmpty) {
				return Optional.empty();
			}
			height++;
		}
		if (height < MIN_HEIGHT || height > MAX_SIZE) {
			return Optional.empty();
		}
		return Optional.of(new PortalShape(axis, pos, width, height));
	}

	public void light(LevelAccessor level) {
		Direction right = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
		BlockState portal = ModBlocks.DUSK_PORTAL.get().defaultBlockState().setValue(DuskPortalBlock.AXIS, axis);
		for (int i = 0; i < width; i++) {
			for (int j = 0; j < height; j++) {
				level.setBlock(bottomLeft.relative(right, i).above(j), portal, 3);
			}
		}
	}

	private static boolean isEmpty(LevelReader level, BlockPos pos) {
		return level.getBlockState(pos).isAir();
	}

	private static boolean isFrame(LevelReader level, BlockPos pos) {
		return level.getBlockState(pos).is(ModBlocks.PORTAL_FRAME.get());
	}
}
