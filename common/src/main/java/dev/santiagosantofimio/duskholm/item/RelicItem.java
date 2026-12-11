package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public abstract class RelicItem extends Item {

	protected RelicItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (!level.isClientSide) {
			activate(level, player);
			level.playSound(null, player.blockPosition(), sound(), SoundSource.PLAYERS, 1.0F, 1.0F);
			player.getCooldowns().addCooldown(this, DuskholmConfig.get().relicCooldownTicks());
		}
		return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
	}

	@Override
	public void appendHoverText(ItemStack stack, Level world, List<Component> lines, TooltipFlag flag) {
		lines.add(new TranslatableComponent(getDescriptionId().replace("item.", "tooltip.")).withStyle(ChatFormatting.GRAY));
	}

	protected abstract void activate(Level level, Player player);

	protected abstract SoundEvent sound();
}
