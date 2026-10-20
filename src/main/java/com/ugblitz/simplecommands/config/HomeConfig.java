/**
 * Java Class File to load and manage config for home command set
 */
package com.ugblitz.simplecommands.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ugblitz.simplecommands.SimpleCommands;

import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class HomeConfig {
    private static final Path home_config_file = SimpleCommands.CONFIG_DIR.resolve("home.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static int operator_home_limit = -1;
    public static int player_home_limit = 5;
    public static int sethome_cooldown = 60;
    public static List<String> allowed_dimensions = new ArrayList<>(List.of("minecraft:overworld"));

    public static void loadOrCreate() {
        if (Files.exists(home_config_file)) {
            try (Reader reader = Files.newBufferedReader(home_config_file)) {
                JsonObject home_config_data = JsonParser.parseReader(reader).getAsJsonObject();
                Type listType = new TypeToken<List<String>>() {}.getType();
                operator_home_limit = home_config_data.get("operator_home_limit").getAsInt();
                player_home_limit = home_config_data.get("player_home_limit").getAsInt();
                sethome_cooldown = home_config_data.get("sethome_cooldown").getAsInt();
                allowed_dimensions = GSON.fromJson(home_config_data.get("allowed_dimensions"), listType);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } else {
            try {
                Files.createDirectories(home_config_file.getParent());
                JsonObject default_config = new JsonObject();
                default_config.addProperty("operator_home_limit", operator_home_limit);
                default_config.addProperty("player_home_limit", player_home_limit);
                default_config.addProperty("sethome_cooldown", sethome_cooldown);
                default_config.add("allowed_dimensions", GSON.toJsonTree(allowed_dimensions));
                Files.writeString(home_config_file, GSON.toJson(default_config));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        SimpleCommands.LOGGER.debug("{}",operator_home_limit);
        SimpleCommands.LOGGER.debug("{}",player_home_limit);
        SimpleCommands.LOGGER.debug("{}",sethome_cooldown);
        SimpleCommands.LOGGER.debug("{}",allowed_dimensions);
    }
}
