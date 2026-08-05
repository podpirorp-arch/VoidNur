package com.voidnur.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.voidnur.client.VoidNur;
import com.voidnur.client.modules.Module;
import com.voidnur.client.modules.ModuleManager;
import net.minecraft.client.Minecraft;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String CONFIG_FILE = "voidnur_config.json";

    // Путь к папке .minecraft/config/voidnur/
    private static Path getConfigPath() {
        Path configDir = Paths.get(Minecraft.getInstance().gameDir.getAbsolutePath(), "config", "voidnur");
        try {
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
            }
        } catch (IOException e) {
            VoidNur.LOGGER.error("Не удалось создать папку конфигурации: " + e.getMessage());
        }
        return configDir.resolve(CONFIG_FILE);
    }

    // Сохранение настроек
    public static void saveConfig() {
        try {
            JsonObject root = new JsonObject();
            JsonObject modules = new JsonObject();

            ModuleManager moduleManager = VoidNur.moduleManager;
            if (moduleManager != null) {
                for (Module module : moduleManager.getModules()) {
                    modules.addProperty(module.getName(), module.isEnabled());
                }
            }

            root.add("modules", modules);
            root.addProperty("version", "1.0.0");

            String json = GSON.toJson(root);

            try (FileWriter writer = new FileWriter(getConfigPath().toFile())) {
                writer.write(json);
            }

            VoidNur.LOGGER.info("Конфигурация сохранена в " + getConfigPath());
        } catch (IOException e) {
            VoidNur.LOGGER.error("Ошибка при сохранении конфигурации: " + e.getMessage());
        }
    }

    // Загрузка настроек
    public static void loadConfig() {
        try {
            Path configPath = getConfigPath();
            if (!Files.exists(configPath)) {
                VoidNur.LOGGER.info("Файл конфигурации не найден, создаётся новый...");
                saveConfig(); // Создаём файл с настройками по умолчанию
                return;
            }

            String json = new String(Files.readAllBytes(configPath));
            JsonObject root = GSON.fromJson(json, JsonObject.class);

            if (root.has("modules")) {
                JsonObject modules = root.getAsJsonObject("modules");
                ModuleManager moduleManager = VoidNur.moduleManager;

                if (moduleManager != null) {
                    for (Module module : moduleManager.getModules()) {
                        if (modules.has(module.getName())) {
                            boolean enabled = modules.get(module.getName()).getAsBoolean();
                            if (enabled != module.isEnabled()) {
                                module.toggle(); // Применяем состояние из конфига
                            }
                        }
                    }
                }
            }

            VoidNur.LOGGER.info("Конфигурация загружена из " + configPath);
        } catch (IOException e) {
            VoidNur.LOGGER.error("Ошибка при загрузке конфигурации: " + e.getMessage());
        }
    }
}
