package com.ugblitz.simplecommands.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.ugblitz.simplecommands.SimpleCommands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class HelloCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("hello").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal("Hello!"),false);
                    System.out.println(SimpleCommands.ROOT);
                    return Command.SINGLE_SUCCESS;
                })
        );
    }
}
