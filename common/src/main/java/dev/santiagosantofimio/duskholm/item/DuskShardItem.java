package dev.santiagosantofimio.duskholm.item;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.world.DuskholmDimensions;
import dev.santiagosantofimio.duskholm.world.PortalShape;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class DuskShardItem extends Item {

	public DuskShardItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos clicked = context.getClickedPos();
		if (!level.getBlockState(clicked).is(ModBlocks.PORTAL_FRAME.get())) {
			return InteractionResult.PASS;
		}
		if (level.isClientSide) {
			return InteractionResult.SUCCESS;
		}
		Player player = context.getPlayer();
		if (!DuskholmDimensions.isPortalDimension(level.dimension())) {
			notify(player, "message.duskholm.portal_wrong_dimension");
			return InteractionResult.FAIL;
		}
		BlockPos start = clicked.relative(context.getClickedFace());
		Optional<PortalShape> shape = PortalShape.find(level, start, Direction.Axis.X);
		if (!shape.isPresent()) {
			shape = PortalShape.find(level, start, Direction.Axis.Z);
		}
		if (!shape.isPresent()) {
			notify(player, "message.duskholm.portal_invalid");
			return InteractionResult.FAIL;
		}
		shape.get().light(level);
		level.playSound(null, start, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.0F, 0.7F);
		if (player == null || !player.abilities.instabuild) {
			context.getItemInHand().shrink(1);
		}
		return InteractionResult.CONSUME;
	}

	private static void notify(Player player, String key) {
		if (player != null) {
			player.displayClientMessage(new TranslatableComponent(key), true);
		}
	}
}
