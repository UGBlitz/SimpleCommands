/**
 * Java Class File for Minecraft command /sethome
 * Used to set a home for a specific uuid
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

public class SetHomeCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("sethome")
                .requires(source -> CommandConfig.home_command_permission || source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                .then(
                    Commands.argument("home", StringArgumentType.word())
                        .executes(
                            context -> {
                                String homeName = StringArgumentType.getString(context, "home");
                                context.getSource().sendSuccess(() -> Component.literal("sethome"+" "+homeName),false);
                                return Command.SINGLE_SUCCESS;
                            }
                        )
                )
        );
    }
}
