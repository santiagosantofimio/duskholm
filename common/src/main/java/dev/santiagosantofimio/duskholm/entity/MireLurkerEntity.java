package dev.santiagosantofimio.duskholm.entity;

import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import dev.santiagosantofimio.duskholm.registry.ModSounds;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class MireLurkerEntity extends Monster {

	private static final double LURE_RANGE = 9.0;
	private static final double LURE_PULL = 0.14;
	private static final int LURE_INTERVAL = 5;
	private static final EntityDataAccessor<Boolean> BURIED = SynchedEntityData.defineId(MireLurkerEntity.class, EntityDataSerializers.BOOLEAN);
	private static final double AMBUSH_DISTANCE = 5.0;

	public MireLurkerEntity(EntityType<? extends MireLurkerEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, 16.0)
				.add(Attributes.MOVEMENT_SPEED, 0.28)
				.add(Attributes.ATTACK_DAMAGE, DuskholmConfig.get().mireLurkerDamage())
				.add(Attributes.FOLLOW_RANGE, 16.0);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new LeapAtTargetGoal(this, 0.4F));
		goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, false));
		goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.8) {
			@Override
			public boolean canUse() {
				return !isBuried() && super.canUse();
			}
		});
		goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true) {
			@Override
			protected double getFollowDistance() {
				return isOnMud() ? AMBUSH_DISTANCE : super.getFollowDistance();
			}
		});
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(BURIED, false);
	}

	public boolean isBuried() {
		return entityData.get(BURIED);
	}

	@Override
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);
		if (isBuried()) {
			lureNearbyPlayers();
		}
		boolean hidden = getTarget() == null && onGround() && level.getBlockState(getOnPos()).is(Blocks.MUD);
		if (hidden != isBuried()) {
			entityData.set(BURIED, hidden);
			if (hidden) {
				getNavigation().stop();
			}
		}
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return isBuried() ? null : ModSounds.MIRE_LURKER.ambient().get();
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.MIRE_LURKER.hurt().get();
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.MIRE_LURKER.death().get();
	}

	private boolean isOnMud() {
		return level().getBlockState(getOnPos()).is(Blocks.MUD);
	}

	private void lureNearbyPlayers() {
		if (tickCount % LURE_INTERVAL != 0) {
			return;
		}
		for (Player player : level().players()) {
			double distance = distanceTo(player);
			if (player.isSpectator() || player.isCreative() || player.isShiftKeyDown() || !player.onGround() || distance > LURE_RANGE) {
				continue;
			}
			Vec3 pull = position().subtract(player.position()).multiply(1.0, 0.0, 1.0).normalize().scale(LURE_PULL);
			player.setDeltaMovement(pull);
			player.syncVelocity = true;
		}
	}
}
