package dev.santiagosantofimio.duskholm.command;

import com.mojang.brigadier.CommandDispatcher;
import dev.santiagosantofimio.duskholm.config.DuskholmConfig;
import dev.santiagosantofimio.duskholm.world.DuskholmSavedData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.TranslatableComponent;

public final class DuskholmCommands {

	private DuskholmCommands() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("duskholm")
				.then(Commands.literal("reload")
						.requires(source -> source.hasPermission(2))
						.executes(context -> {
							DuskholmConfig.reload();
							context.getSource().sendSuccess(new TranslatableComponent("command.duskholm.reload"), true);
							return 1;
						}))
				.then(Commands.literal("status")
						.requires(source -> source.hasPermission(2))
						.executes(context -> {
							int defeated = DuskholmSavedData.get(context.getSource().getServer()).bossDefeatedCount();
							context.getSource().sendSuccess(new TranslatableComponent("command.duskholm.status", defeated), false);
							return defeated;
						})));
	}
}
