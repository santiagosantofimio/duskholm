package dev.santiagosantofimio.duskholm.entity;

import net.minecraft.world.entity.Entity;
import dev.santiagosantofimio.duskholm.registry.ModSounds;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import dev.santiagosantofimio.duskholm.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.Saddleable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class GloomhornEntity extends PathfinderMob implements Saddleable, PlayerRideableJumping {

	private static final EntityDataAccessor<Boolean> TAMED = SynchedEntityData.defineId(GloomhornEntity.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(GloomhornEntity.class, EntityDataSerializers.BOOLEAN);
	private static final int TAME_ODDS = 3;
	private static final float RIDDEN_SPEED_FACTOR = 1.25F;

	private float pendingJump;

	public GloomhornEntity(EntityType<? extends GloomhornEntity> type, Level level) {
		super(type, level);
		maxUpStep = 1.0F;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 20.0)
				.add(Attributes.MOVEMENT_SPEED, 0.22)
				.add(Attributes.ATTACK_DAMAGE, DuskholmConfig.get().gloomhornDamage())
				.add(Attributes.FOLLOW_RANGE, 16.0)
				.add(Attributes.KNOCKBACK_RESISTANCE, 0.3);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
		goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.9));
		goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6.0F));
		goalSelector.addGoal(4, new RandomLookAroundGoal(this));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
	}

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
		entityData.define(TAMED, false);
		entityData.define(SADDLED, false);
	}

	@Override
	public void addAdditionalSaveData(CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putBoolean("Tamed", isTamed());
		tag.putBoolean("Saddled", isSaddled());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		entityData.set(TAMED, tag.getBoolean("Tamed"));
		entityData.set(SADDLED, tag.getBoolean("Saddled"));
	}

	public boolean isTamed() {
		return entityData.get(TAMED);
	}

	public void tame() {
		entityData.set(TAMED, true);
		setPersistenceRequired();
		setTarget(null);
		setLastHurtByMob(null);
	}

	@Override
	public boolean canAttack(LivingEntity target) {
		return !(isTamed() && target instanceof Player) && super.canAttack(target);
	}

	@Override
	protected InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (!isTamed() && stack.is(ModItems.GLOW_BLOOM.get())) {
			if (level instanceof ServerLevel serverLevel) {
				if (!player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				boolean accepted = player.getAbilities().instabuild || random.nextInt(TAME_ODDS) == 0;
				if (accepted) {
					tame();
				}
				serverLevel.sendParticles(accepted ? ParticleTypes.HEART : ParticleTypes.SMOKE, getX(), getY() + 1.4, getZ(), 7,
						0.5, 0.3, 0.5, 0.02);
			}
			return InteractionResult.sidedSuccess(level.isClientSide);
		}
		if (isSaddled() && !isVehicle() && !player.isSecondaryUseActive()) {
			if (!level.isClientSide) {
				player.startRiding(this);
			}
			return InteractionResult.sidedSuccess(level.isClientSide);
		}
		return super.mobInteract(player, hand);
	}

	@Override
	public boolean isSaddleable() {
		return isAlive() && isTamed();
	}

	@Override
	public void equipSaddle(SoundSource source) {
		entityData.set(SADDLED, true);
		if (source != null) {
			level.playSound(null, this, SoundEvents.HORSE_SADDLE, source, 0.5F, 1.0F);
		}
	}

	@Override
	public boolean isSaddled() {
		return entityData.get(SADDLED);
	}

	@Override
	protected void dropEquipment() {
		super.dropEquipment();
		if (isSaddled()) {
			spawnAtLocation(Items.SADDLE);
		}
	}

	@Override
	public Entity getControllingPassenger() {
		return isSaddled() && getFirstPassenger() instanceof Player player ? player : null;
	}

	@Override
	public boolean canBeControlledByRider() {
		return getControllingPassenger() instanceof Player;
	}

	@Override
	public void travel(Vec3 travelVector) {
		if (!isAlive() || !isVehicle() || !(getControllingPassenger() instanceof Player player)) {
			flyingSpeed = 0.02F;
			super.travel(travelVector);
			return;
		}
		setRot(player.getYRot(), player.getXRot() * 0.5F);
		yRotO = getYRot();
		yBodyRot = getYRot();
		yHeadRot = getYRot();
		float forward = player.zza <= 0.0F ? player.zza * 0.25F : player.zza;
		if (isControlledByLocalInstance() && onGround && pendingJump > 0.0F) {
			launch(pendingJump);
			pendingJump = 0.0F;
		}
		flyingSpeed = getSpeed() * 0.1F;
		if (isControlledByLocalInstance()) {
			setSpeed((float) getAttributeValue(Attributes.MOVEMENT_SPEED) * RIDDEN_SPEED_FACTOR);
			super.travel(new Vec3(player.xxa * 0.5F, travelVector.y, forward));
		} else {
			setDeltaMovement(Vec3.ZERO);
		}
		calculateEntityAnimation(this, false);
	}

	public void launch(float scale) {
		float yaw = getYRot() * ((float) Math.PI / 180.0F);
		double forward = JumpArc.FULL_FORWARD * scale;
		Vec3 motion = getDeltaMovement();
		setDeltaMovement(motion.x - Math.sin(yaw) * forward, JumpArc.FULL_VERTICAL * scale, motion.z + Math.cos(yaw) * forward);
		hasImpulse = true;
	}

	@Override
	public void onPlayerJump(int chargePower) {
		if (isSaddled()) {
			pendingJump = JumpArc.scaleFor(chargePower);
		}
	}

	@Override
	public boolean canJump() {
		return isSaddled();
	}

	@Override
	public void handleStartJump(int chargePower) {
		playSound(SoundEvents.GOAT_LONG_JUMP, 0.8F, 0.8F);
	}

	@Override
	public void handleStopJump() {
	}

	@Override
	public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
		return !isSaddled() && super.causeFallDamage(distance, multiplier, source);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return ModSounds.GLOOMHORN.ambient().get();
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.GLOOMHORN.hurt().get();
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.GLOOMHORN.death().get();
	}
}
