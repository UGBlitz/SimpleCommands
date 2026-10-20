package com.ugblitz.simplecommands.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class ByeCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("bye").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal("Bye!"),false);
                    return Command.SINGLE_SUCCESS;
                })
        );
    }
}
