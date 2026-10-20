/**
 * Java Class File to load and manage command config file
 */
package com.ugblitz.simplecommands.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ugblitz.simplecommands.SimpleCommands;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class CommandConfig {
    private static final Path command_config_file = SimpleCommands.CONFIG_DIR.resolve("commands.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static boolean home_command_enabled = true;
    public static boolean home_command_permission = true;

    public static void loadOrCreate() {
        if (Files.exists(command_config_file)) {
            try (Reader reader = Files.newBufferedReader(command_config_file)) {
                JsonObject command_config_data = JsonParser.parseReader(reader).getAsJsonObject();
                home_command_enabled = command_config_data.get("home_command_enabled").getAsBoolean();
                home_command_permission = command_config_data.get("home_command_permission").getAsBoolean();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } else {
            try {
                Files.createDirectories(command_config_file.getParent());
                JsonObject default_config = new JsonObject();
                default_config.addProperty("home_command_enabled", home_command_enabled);
                default_config.addProperty("home_command_permission", home_command_permission);
                Files.writeString(command_config_file, GSON.toJson(default_config));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        SimpleCommands.LOGGER.debug("{}",home_command_enabled);
        SimpleCommands.LOGGER.debug("{}",home_command_permission);
    }
}
