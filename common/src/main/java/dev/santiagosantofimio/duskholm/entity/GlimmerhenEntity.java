package dev.santiagosantofimio.duskholm.entity;

import java.util.List;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.server.level.ServerLevel;
import dev.santiagosantofimio.duskholm.registry.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class GlimmerhenEntity extends PathfinderMob {

	private static final int WARNING_INTERVAL = 40;
	private static final double WARNING_RANGE = 14.0;
	public GlimmerhenEntity(EntityType<? extends GlimmerhenEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 6.0)
				.add(Attributes.MOVEMENT_SPEED, 0.25);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new PanicGoal(this, 1.4));
		goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0));
		goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6.0F));
		goalSelector.addGoal(4, new RandomLookAroundGoal(this));
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return ModSounds.GLIMMERHEN.ambient().get();
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.GLIMMERHEN.hurt().get();
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.GLIMMERHEN.death().get();
	}

	@Override
	public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
		return false;
	}

	@Override
	protected void customServerAiStep(ServerLevel serverWorld) {
		super.customServerAiStep(serverWorld);
		if (tickCount % WARNING_INTERVAL != 0) {
			return;
		}
		List<Monster> threats = level().getEntitiesOfClass(Monster.class, getBoundingBox().inflate(WARNING_RANGE));
		if (threats.isEmpty()) {
			return;
		}
		threats.forEach(threat -> threat.addEffect(new MobEffectInstance(MobEffects.GLOWING, WARNING_INTERVAL + 10)));
		playSound(ModSounds.GLIMMERHEN.hurt().get(), 1.0F, 1.6F);
	}
}
