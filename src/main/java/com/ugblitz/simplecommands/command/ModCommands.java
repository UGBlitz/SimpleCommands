package com.ugblitz.simplecommands.command;

import com.ugblitz.simplecommands.command.home.DelHomeCommand;
import com.ugblitz.simplecommands.command.home.HomeCommand;
import com.ugblitz.simplecommands.command.home.HomesCommand;
import com.ugblitz.simplecommands.command.home.SetHomeCommand;
import com.ugblitz.simplecommands.config.CommandConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public class ModCommands {

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        HelloCommand.register(event.getDispatcher());
        ByeCommand.register(event.getDispatcher());
        if (CommandConfig.home_command_enabled) {
            DelHomeCommand.register(event.getDispatcher());
            SetHomeCommand.register(event.getDispatcher());
            HomeCommand.register(event.getDispatcher());
            HomesCommand.register(event.getDispatcher());
        }
    }
}
