package dev.santiagosantofimio.duskholm.block;

import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.world.DuskPortalTravel;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DuskPortalBlock extends Block {

	public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;

	private static final VoxelShape SHAPE_X = Block.box(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
	private static final VoxelShape SHAPE_Z = Block.box(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);
	private static final Map<UUID, long[]> WAITING = new HashMap<>();

	public DuskPortalBlock(Properties properties) {
		super(properties);
		registerDefaultState(stateDefinition.any().setValue(AXIS, Direction.Axis.X));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return state.getValue(AXIS) == Direction.Axis.X ? SHAPE_X : SHAPE_Z;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(AXIS);
	}

	@Override
	public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
			LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
		Direction.Axis plane = state.getValue(AXIS);
		boolean inPlane = direction.getAxis() == Direction.Axis.Y || direction.getAxis() == plane;
		if (inPlane && !neighborState.is(this) && !neighborState.is(ModBlocks.PORTAL_FRAME.get())) {
			return Blocks.AIR.defaultBlockState();
		}
		return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
	}

	@Override
	public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
		if (level.isClientSide || !(entity instanceof ServerPlayer player) || player.isPassenger()) {
			return;
		}
		int required = player.getAbilities().invulnerable ? 1 : DuskholmConfig.get().portalTransitionTicks();
		long now = level.getGameTime();
		long[] progress = WAITING.get(player.getUUID());
		if (progress == null || now - progress[1] > 2) {
			progress = new long[] {0, now};
			WAITING.put(player.getUUID(), progress);
		}
		progress[0]++;
		progress[1] = now;
		if (progress[0] >= required) {
			WAITING.remove(player.getUUID());
			DuskPortalTravel.travel(player);
		}
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, Random random) {
		if (random.nextInt(4) == 0) {
			level.addParticle(ParticleTypes.REVERSE_PORTAL,
					pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(),
					0.0, 0.05, 0.0);
		}
	}
}
