package dev.santiagosantofimio.duskholm.entity;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import dev.santiagosantofimio.duskholm.registry.ModSounds;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public class ShadeEntity extends Monster {

	private static final int BLINK_COOLDOWN = 100;
	private static final int DARKNESS_TICKS = 70;
	private int blinkCooldown = BLINK_COOLDOWN;
	public ShadeEntity(EntityType<? extends ShadeEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, 18.0)
				.add(Attributes.MOVEMENT_SPEED, 0.26)
				.add(Attributes.ATTACK_DAMAGE, DuskholmConfig.get().shadeDamage())
				.add(Attributes.FOLLOW_RANGE, 24.0);
	}

	public static boolean checkSpawn(EntityType<ShadeEntity> type, ServerLevelAccessor level, EntitySpawnReason reason,
			BlockPos pos, RandomSource random) {
		return Monster.checkMonsterSpawnRules(type, level, reason, pos, random);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, false));
		goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.8));
		goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
		goalSelector.addGoal(4, new RandomLookAroundGoal(this));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return ModSounds.SHADE.ambient().get();
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.SHADE.hurt().get();
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.SHADE.death().get();
	}

	@Override
	protected void customServerAiStep(ServerLevel serverWorld) {
		super.customServerAiStep(serverWorld);
		if (blinkCooldown > 0) {
			blinkCooldown--;
			return;
		}
		if (!(getTarget() instanceof Player player) || distanceToSqr(player) < 25.0 || distanceToSqr(player) > 400.0 || isWatchedBy(player)) {
			return;
		}
		Vec3 behind = player.position().subtract(Vec3.directionFromRotation(0.0F, player.getYRot()).scale(2.0));
		if (randomTeleport(behind.x, behind.y + 1.0, behind.z, true, state -> false)) {
			playSound(ModSounds.SHADE.ambient().get(), 1.0F, 1.5F);
			blinkCooldown = BLINK_COOLDOWN;
		}
	}

	private boolean isWatchedBy(Player player) {
		Vec3 toMe = getEyePosition().subtract(player.getEyePosition()).normalize();
		return player.getViewVector(1.0F).dot(toMe) > 0.5 && player.hasLineOfSight(this);
	}

	@Override
	public boolean doHurtTarget(ServerLevel serverWorld, Entity target) {
		boolean hurt = super.doHurtTarget(serverWorld, target);
		if (hurt && target instanceof LivingEntity living) {
			living.addEffect(new MobEffectInstance(MobEffects.DARKNESS, DARKNESS_TICKS), this);
		}
		return hurt;
	}
}
