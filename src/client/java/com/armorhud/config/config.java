package com.armorhud.config;

import com.armorhud.armorHud;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Properties;

public class config {

    public static boolean BETTER_MOUNT_HUD = false;
    public static boolean DOUBLE_HOTBAR = false;
    public static final configEntry<Boolean> ARMOR_HUD =
            new configEntry<>("armor_hud", false,
            Boolean::parseBoolean, Objects::toString);
    public static boolean DISABLE_ARMOR_BAR = false;
    public static Position position = Position.FOODBAR;
    public static boolean RTL = false;
    public static boolean TRIM_EMPTY_SLOTS = false;
    public static boolean ACCESSORIES = false;
    public static boolean ACCESSORIES_ARROW = false;
    public static boolean ACCESSORIES_CAPE = false;
    public static boolean ACCESSORIES_BACK = false;
    public static boolean ACCESSORIES_WRIST = false;
    public static boolean ACCESSORIES_BELT = false;
    public static final configEntry<Boolean> ACCESSORIES_CHARM =
            new configEntry<>("accessories_charm", false,
                    Boolean::parseBoolean, Objects::toString);

    private static final List<ConfigValue> CONFIG_OPTIONS = List.of(
            ARMOR_HUD,
            ACCESSORIES_CHARM
    );

    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("armorhud.properties");

    public enum Position {
        FOODBAR("config.armorposition.foodbar"),
        HEALTHBAR("config.armorposition.healthbar"),
        HOTBAR_LEFT("config.armorposition.hotbar_left"),
        HOTBAR_RIGHT("config.armorposition.hotbar_right");

        private final String key;
        Position(String key) {
            this.key = key;
        }

        public Component getDisplayName() {
            return Component.translatable(this.key);
        }
    }

    public static void write(Properties properties) {
        for ( ConfigValue option : CONFIG_OPTIONS ) {
            properties.setProperty(option.getKey(), option.serialize());
        }

        properties.setProperty("disable_armor_bar", Boolean.toString(DISABLE_ARMOR_BAR));

        properties.setProperty("position", position.name());
        properties.setProperty("trim_empty_slots", Boolean.toString(DISABLE_ARMOR_BAR));
        properties.setProperty("right_to_left", Boolean.toString(RTL));

        properties.setProperty("better_mount_hud", Boolean.toString(BETTER_MOUNT_HUD));
        properties.setProperty("double_hotbar", Boolean.toString(DOUBLE_HOTBAR));
        properties.setProperty("accessories", Boolean.toString(ACCESSORIES));

        properties.setProperty("accessories_arrow", Boolean.toString(ACCESSORIES_ARROW));
        properties.setProperty("accessories_cape", Boolean.toString(ACCESSORIES_CAPE));
        properties.setProperty("accessories_back", Boolean.toString(ACCESSORIES_BACK));
        properties.setProperty("accessories_wrist", Boolean.toString(ACCESSORIES_WRIST));
        properties.setProperty("accessories_belt", Boolean.toString(ACCESSORIES_BELT));
    }

    public void read(Properties properties) {
        for ( ConfigValue option : CONFIG_OPTIONS ) {
            option.deserialize(
                    properties.getProperty(option.getKey(), option.getDefaultSerialized())
            );
        }

        DISABLE_ARMOR_BAR = Boolean.parseBoolean(properties.getProperty("disable_armor_bar", "false"));

        position = Position.valueOf(properties.getProperty("position", "FOODBAR"));
        RTL = Boolean.parseBoolean(properties.getProperty("right_to_left", "false"));
        TRIM_EMPTY_SLOTS = Boolean.parseBoolean(properties.getProperty("trim_empty_slots", "false"));

        BETTER_MOUNT_HUD = Boolean.parseBoolean(properties.getProperty("better_mount_hud", "false"));
        DOUBLE_HOTBAR = Boolean.parseBoolean(properties.getProperty("double_hotbar", "false"));
        ACCESSORIES = Boolean.parseBoolean(properties.getProperty("accessories", "false"));

        ACCESSORIES_ARROW = Boolean.parseBoolean(properties.getProperty("accessories_arrow", "false"));
        ACCESSORIES_CAPE = Boolean.parseBoolean(properties.getProperty("accessories_cape", "false"));
        ACCESSORIES_BACK = Boolean.parseBoolean(properties.getProperty("accessories_back", "false"));
        ACCESSORIES_WRIST = Boolean.parseBoolean(properties.getProperty("accessories_wrist", "false"));
        ACCESSORIES_BELT = Boolean.parseBoolean(properties.getProperty("accessories_belt", "false"));
    }

    public static void save() {
        Properties properties = new Properties();
        write(properties);

        if (!Files.exists(CONFIG_PATH)) {
            try {
                Files.createFile(CONFIG_PATH);
            } catch (IOException e) {
                armorHud.LOGGER.error("Failed to create config file");
            }
        }

        try {
            properties.store(Files.newOutputStream(CONFIG_PATH), "Simple Armor Hud config file");
        } catch (IOException e) {
            armorHud.LOGGER.error("Failed to write config");
        }
    }

    public void load() {
        Properties properties = new Properties();

        if (!Files.exists(CONFIG_PATH)) {
            try {
                Files.createFile(CONFIG_PATH);
                save();
            } catch (IOException e) {
                armorHud.LOGGER.error("Failed to create config file");
            }
        }

        try {
            properties.load(Files.newInputStream(CONFIG_PATH));
        } catch (IOException e) {
            armorHud.LOGGER.error("Failed to read config");
        }

        read(properties);
    }

}
