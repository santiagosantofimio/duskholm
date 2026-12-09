package dev.santiagosantofimio.duskholm.command;

import com.mojang.brigadier.CommandDispatcher;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import dev.santiagosantofimio.duskholm.world.DuskholmSavedData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class DuskholmCommands {

	private DuskholmCommands() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("duskholm")
				.then(Commands.literal("reload")
						.requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
						.executes(context -> {
							DuskholmConfig.reload();
							context.getSource().sendSuccess(() -> Component.translatable("command.duskholm.reload"), true);
							return 1;
						}))
				.then(Commands.literal("status")
						.requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
						.executes(context -> {
							int defeated = DuskholmSavedData.get(context.getSource().getServer()).bossDefeatedCount();
							context.getSource().sendSuccess(() -> Component.translatable("command.duskholm.status", defeated), false);
							return defeated;
						})));
	}
}
