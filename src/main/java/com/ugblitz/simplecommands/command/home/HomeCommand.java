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
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.level.Level;

import java.util.Objects;
import java.util.Set;

public class HomeCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("home")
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
                                    Home home = HomeManager.getHome(uuid, home_name);
                                    String dimension = home.dimension;
                                    if (Objects.equals(dimension, "ERROR_HOME_NOT_FOUND")) {
                                        context.getSource().sendFailure(Component.literal("No home exists with that name."));
                                        return 0;
                                    }
                                    if (!HomeConfig.allowed_dimensions.contains(dimension)){
                                        context.getSource().sendFailure(Component.literal("Home cannot be accessed in the target dimension."));
                                        return 0;
                                    }
                                    //noinspection resource
                                    MinecraftServer server = player.level().getServer();
                                    Identifier location = Identifier.parse(dimension);
                                    ResourceKey<Level> dimensionKey = ResourceKey.create(Registries.DIMENSION, location);
                                    ServerLevel destination_level = server.getLevel(dimensionKey);
                                    if (destination_level == null) {
                                        context.getSource().sendFailure(Component.literal("Dimension doesn't exist. Was it removed?"));
                                        SimpleCommands.LOGGER.warn("Requested dimension {} doesn't exist.", dimension);
                                        return 0;
                                    }
                                    boolean success = player.teleportTo(destination_level, home.x, home.y, home.z, Set.of(), player.getYRot(), player.getXRot(), true);
                                    if (!success) {
                                        context.getSource().sendFailure(Component.literal("Failed to teleport to home."));
                                        return 0;
                                    }
                                } catch (CommandSyntaxException e) {
                                    context.getSource().sendFailure(Component.literal("Cannot execute this command as a non player."));
                                    SimpleCommands.LOGGER.error("Failed to get homes. Command was run by a non player", e);
                                    return 0;
                                }
                                context.getSource().sendSuccess(() -> Component.literal("Successfully teleported to home "+home_name),false);
                                return Command.SINGLE_SUCCESS;
                            }
                        )
                )
        );
    }
}
