package com.ugblitz.simplecommands;

import com.mojang.logging.LogUtils;
import com.ugblitz.simplecommands.config.CommandConfig;
import com.ugblitz.simplecommands.config.HomeConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import org.slf4j.Logger;

import java.nio.file.Path;

@Mod(SimpleCommands.MOD_ID)
public class SimpleCommands {
    public static final String MOD_ID = "simplecommands";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final Path ROOT = FMLPaths.GAMEDIR.get();
    public static final Path CONFIG_DIR = FMLPaths.CONFIGDIR.get().resolve("simplecommands");
    public static final Path DATA_DIR = ROOT.resolve("simplecommands");

    public SimpleCommands() {
        HomeConfig.loadOrCreate();
        CommandConfig.loadOrCreate();
    }
}
