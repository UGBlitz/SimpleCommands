/**
 * Java Class File for Minecraft command /delhome
 * Used to delete a home for a specific uuid
 */
package com.ugblitz.simplecommands.command.home;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.ugblitz.simplecommands.SimpleCommands;
import com.ugblitz.simplecommands.config.CommandConfig;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.Permissions;

public class DelHomeCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("delhome")
                .requires(source -> CommandConfig.home_command_permission || source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                .then(
                    Commands.argument("home", StringArgumentType.word())
                        .executes(
                            context -> {
                                String homeName = StringArgumentType.getString(context, "home");
                                if (!homeName.matches("[A-Za-z0-9_]+")) {
                                    context.getSource().sendFailure(Component.literal("Home name can only contain letters, numbers, and underscores."));
                                    return 0;
                                }
                                context.getSource().sendSuccess(() -> Component.literal("delhome"+" "+homeName),false);
                                return Command.SINGLE_SUCCESS;
                            }
                        )
                )
        );
    }
}
