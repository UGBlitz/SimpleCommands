package com.ugblitz.simplecommands.command.home;

import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.ugblitz.simplecommands.SimpleCommands;
import com.ugblitz.simplecommands.config.CommandConfig;
import com.ugblitz.simplecommands.internal.home.HomeManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;

public class HomesCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("homes")
                .requires(source -> CommandConfig.home_command_permission || source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                .executes(
                    context -> {
                        try {
                            ServerPlayer player = context.getSource().getPlayerOrException();
                            String uuid = player.getStringUUID();
                            JsonObject home_save_data = HomeManager.loadHomeSaveData(uuid);
                            if (home_save_data.isEmpty()) {
                                context.getSource().sendSuccess(() -> Component.literal("You have no saved homes."), false);
                                return Command.SINGLE_SUCCESS;
                            }
                            for (String home_name : home_save_data.keySet()) {
                                JsonObject home = home_save_data.getAsJsonObject(home_name);
                                context.getSource().sendSuccess(
                                    () -> Component.literal(
                                        "Home "
                                        +home_name
                                        +" at "
                                        +(int) Math.floor(home.get("x").getAsDouble())
                                        +" "
                                        +(int) Math.floor(home.get("y").getAsDouble())
                                        +" "
                                        +(int) Math.floor(home.get("z").getAsDouble())
                                        +" in "
                                        +home.get("dimension").getAsString()
                                    ),
                                    false
                                );
                            }
                        } catch (CommandSyntaxException e) {
                            context.getSource().sendFailure(Component.literal("Cannot execute this command as a non player."));
                            SimpleCommands.LOGGER.error("Failed to get homes. Command was run by a non player", e);
                            return 0;
                        }
                        context.getSource().sendSuccess(() -> Component.literal("Successfully fetched homes"),false);
                        return Command.SINGLE_SUCCESS;
                    }
                )
        );
    }
}
