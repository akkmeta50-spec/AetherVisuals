package dev.aether.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class AetherConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aether-visuals.json");

    public boolean fullbright = false;
    public boolean fpsSaver = false;
    public boolean hud = true;
    public int theme = 0;

    public static AetherConfig load() {
        if (!Files.exists(FILE)) {
            return new AetherConfig();
        }

        try {
            AetherConfig loaded = GSON.fromJson(Files.readString(FILE), AetherConfig.class);
            return loaded == null ? new AetherConfig() : loaded;
        } catch (Exception exception) {
            System.err.println("[Aether Visuals] Config could not be loaded: " + exception.getMessage());
            return new AetherConfig();
        }
    }

    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException exception) {
            System.err.println("[Aether Visuals] Config could not be saved: " + exception.getMessage());
        }
    }
}
