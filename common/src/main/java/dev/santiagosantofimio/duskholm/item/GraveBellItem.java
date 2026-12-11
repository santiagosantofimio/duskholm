package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class GraveBellItem extends RelicItem {

	public GraveBellItem(Properties properties) {
		super(properties);
	}

	@Override
	protected void activate(Level level, Player player) {
		DuskholmConfig config = DuskholmConfig.get();
		level.getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(config.graveBellRange()))
				.forEach(monster -> monster.addEffect(new MobEffectInstance(MobEffects.GLOWING, config.graveBellTicks())));
	}

	@Override
	protected SoundEvent sound() {
		return SoundEvents.BELL_BLOCK;
	}
}
