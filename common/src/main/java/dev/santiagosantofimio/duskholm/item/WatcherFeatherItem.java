package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class WatcherFeatherItem extends RelicItem {

	public WatcherFeatherItem(Properties properties) {
		super(properties);
	}

	@Override
	protected void activate(Level level, Player player) {
		player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, DuskholmConfig.get().watcherFeatherTicks()));
	}

	@Override
	protected SoundEvent sound() {
		return SoundEvents.PHANTOM_FLAP;
	}
}
