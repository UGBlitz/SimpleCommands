/**
 * Java Class File for Minecraft command /delhome
 * Used to delete a home for a specific uuid
 */
package com.ugblitz.simplecommands.command.home;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.ugblitz.simplecommands.SimpleCommands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class DelHomeCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("delhome")
                .then(
                    Commands.argument("home", StringArgumentType.word())
                        .executes(
                            context -> {
                                String homeName = StringArgumentType.getString(context, "home");
                                context.getSource().sendSuccess(() -> Component.literal("delhome"+" "+homeName),false);
                                return Command.SINGLE_SUCCESS;
                            }
                        )
                )
        );
    }
}
