package dev.santiagosantofimio.duskholm.block;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.world.AltarTravel;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import java.util.Random;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class StarAltarBlock extends Block {
	public static final int RING_RADIUS = 3;
	public static final int TICK_INTERVAL = 5;

	public StarAltarBlock(Properties properties) {
		super(properties);
	}

	public static List<BlockPos> pillarPositions(BlockPos center) {
		return Arrays.asList(
				center.relative(Direction.NORTH, RING_RADIUS),
				center.relative(Direction.SOUTH, RING_RADIUS),
				center.relative(Direction.EAST, RING_RADIUS),
				center.relative(Direction.WEST, RING_RADIUS));
	}

	public static boolean isRingComplete(Level level, BlockPos center) {
		for (BlockPos pos : pillarPositions(center)) {
			BlockState state = level.getBlockState(pos);
			if (!state.is(ModBlocks.CONSTELLATION_PILLAR.get()) || !state.getValue(ConstellationPillarBlock.CHARGED)) {
				return false;
			}
		}
		return true;
	}

	public static void setRingCharge(Level level, BlockPos center, boolean charged) {
		for (BlockPos pos : pillarPositions(center)) {
			BlockState state = level.getBlockState(pos);
			if (state.is(ModBlocks.CONSTELLATION_PILLAR.get())) {
				level.setBlock(pos, state.setValue(ConstellationPillarBlock.CHARGED, charged), 3);
			}
		}
	}

	@Override
	public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
		if (!level.isClientSide && !oldState.is(this)) {
			level.getBlockTicks().scheduleTick(pos, this, TICK_INTERVAL);
		}
	}

	@Override
	public void tick(BlockState state, ServerLevel level, BlockPos pos, Random random) {
		AABB area = new AABB(pos.getX(), pos.getY() + 1.0, pos.getZ(), pos.getX() + 1.0, pos.getY() + 3.0, pos.getZ() + 1.0);
		for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, area)) {
			if (!player.isPassenger() && !player.isSpectator()) {
				AltarTravel.touch(level, pos, player);
			}
		}
		level.getBlockTicks().scheduleTick(pos, this, TICK_INTERVAL);
	}
}
