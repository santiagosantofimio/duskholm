package dev.santiagosantofimio.duskholm.block;

import net.minecraft.world.entity.InsideBlockEffectApplier;
import dev.santiagosantofimio.duskholm.world.GeyserLaunch;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MistGeyserBlock extends Block {

	private static final VoxelShape COLLISION = Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);

	public MistGeyserBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return COLLISION;
	}

	@Override
	protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier applier,
			boolean intersects) {
		if (level instanceof ServerLevel serverLevel && entity instanceof ServerPlayer player && !player.isSpectator()
				&& !player.isPassenger() && !player.isShiftKeyDown()) {
			GeyserLaunch.touch(serverLevel, pos, player);
		}
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		level.addParticle(ParticleTypes.CLOUD, pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.4, pos.getY() + 1.0,
				pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.4, 0.0, 0.12 + random.nextDouble() * 0.1, 0.0);
	}
}
