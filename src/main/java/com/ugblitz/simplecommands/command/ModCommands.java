package com.ugblitz.simplecommands.command;

import com.ugblitz.simplecommands.command.home.DelHomeCommand;
import com.ugblitz.simplecommands.command.home.HomeCommand;
import com.ugblitz.simplecommands.command.home.SetHomeCommand;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public class ModCommands {

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        HelloCommand.register(event.getDispatcher());
        ByeCommand.register(event.getDispatcher());
        DelHomeCommand.register(event.getDispatcher());
        SetHomeCommand.register(event.getDispatcher());
        HomeCommand.register(event.getDispatcher());
    }
}
