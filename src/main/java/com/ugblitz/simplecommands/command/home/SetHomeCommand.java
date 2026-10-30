package com.ugblitz.simplecommands.command.home;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.ugblitz.simplecommands.SimpleCommands;
import com.ugblitz.simplecommands.config.CommandConfig;
import com.ugblitz.simplecommands.config.HomeConfig;
import com.ugblitz.simplecommands.internal.home.Home;
import com.ugblitz.simplecommands.internal.home.HomeManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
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
                                String home_name = StringArgumentType.getString(context, "home");
                                if (!home_name.matches("[A-Za-z0-9_]+")) {
                                    context.getSource().sendFailure(Component.literal("Home name can only contain letters, numbers, and underscores."));
                                    return 0;
                                }
                                try {
                                    ServerPlayer player = context.getSource().getPlayerOrException();
                                    String uuid = player.getStringUUID();
                                    int home_limit = HomeConfig.player_home_limit;
                                    if (player.permissions().hasPermission(Permissions.COMMANDS_MODERATOR)) {
                                        home_limit = HomeConfig.operator_home_limit;
                                    }
                                    double x = player.getX();
                                    double y = player.getY();
                                    double z = player.getZ();
                                    //noinspection resource
                                    String dimension = player.level().dimension().identifier().toString();
                                    if (!HomeConfig.allowed_dimensions.contains(dimension)){
                                        context.getSource().sendFailure(Component.literal("Home cannot be created in this dimension."));
                                        return 0;
                                    }
                                    Home home = new Home(x, y, z, dimension);
                                    int result = HomeManager.addHome(uuid, home, home_name, home_limit);
                                    if (result == 1) {
                                        context.getSource().sendFailure(Component.literal("You have reached or somehow exceeded the max number of homes. Try Deleting a few and try again."));
                                        return 0;
                                    } else if (result == 2) {
                                        context.getSource().sendFailure(Component.literal("A home with that name already exists."));
                                        return 0;
                                    }
                                } catch (CommandSyntaxException e) {
                                    context.getSource().sendFailure(Component.literal("Cannot execute this command as a non player."));
                                    SimpleCommands.LOGGER.error("Failed to get homes. Command was run by a non player", e);
                                    return 0;
                                }
                                context.getSource().sendSuccess(() -> Component.literal("Home "+home_name+" saved successfully"),false);
                                return Command.SINGLE_SUCCESS;
                            }
                        )
                )
        );
    }
}
