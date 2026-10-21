package com.ugblitz.simplecommands.internal.home;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ugblitz.simplecommands.SimpleCommands;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class HomeManager {
    private static final Path home_data_dir = SimpleCommands.DATA_DIR.resolve("home");
    // add get delete

    public static int addHome(String uuid, Home home, String home_name, int home_limit) {
        Path home_save_file = home_data_dir.resolve(uuid+".json");
        JsonObject home_save_data = loadHomeSaveData(uuid);
        if (home_limit != -1){
            if (home_save_data.size() >= home_limit) {
                return 1;
            }
        }

        if (doesHomeExist(home_save_data, home_name)) {
            return 2;
        }

        JsonObject home_data = new JsonObject();
        home_data.addProperty("x", home.x);
        home_data.addProperty("y", home.y);
        home_data.addProperty("z", home.z);
        home_data.addProperty("dimension", home.dimension);
        home_save_data.add(home_name, home_data);
        try {
            Files.writeString(home_save_file, home_save_data.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    public static Home getHome(String uuid, String home_name) {
        JsonObject home_save_data = loadHomeSaveData(uuid);
        if (!doesHomeExist(home_save_data, home_name)) {
            return new Home(0,0,0,"ERROR_HOME_NOT_FOUND");
        }
        JsonObject home_data = home_save_data.get(home_name).getAsJsonObject();
        return new Home(home_data.get("x").getAsDouble(), home_data.get("y").getAsDouble(), home_data.get("z").getAsDouble(), home_data.get("dimension").getAsString());
    }

    public static int delHome(String uuid, String home_name) {
        Path home_save_file = home_data_dir.resolve(uuid + ".json");
        JsonObject home_save_data = loadHomeSaveData(uuid);
        if (!doesHomeExist(home_save_data, home_name)) {
            return 1;
        }
        home_save_data.remove(home_name);
        try {
            Files.writeString(home_save_file, home_save_data.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return 0;

    }

    private static boolean doesHomeExist(JsonObject home_save_data, String home) {
        return home_save_data.has(home);
    }

    private static JsonObject loadHomeSaveData(String uuid) {
        Path home_save_file = home_data_dir.resolve(uuid+".json");
        try {
            Files.createDirectories(home_data_dir);

            if (Files.notExists(home_save_file)) {
                Files.writeString(home_save_file, "{}");
            }

            try (Reader reader = Files.newBufferedReader(home_save_file)) {
                return JsonParser.parseReader(reader).getAsJsonObject();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
