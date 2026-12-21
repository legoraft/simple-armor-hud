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

    public static final configEntry<Boolean> ARMOR_HUD =
            new configEntry<>("armor_hud", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> DISABLE_ARMOR_BAR =
            new configEntry<>("disable_armor_bar", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Position> POSITION =
            new configEntry<>("position", Position.FOODBAR,
                    Position::valueOf, Position::name);

    public static final configEntry<Boolean> TRIM_EMPTY_SLOTS =
            new configEntry<>("trim_empty_slots", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> RTL =
            new configEntry<>("right_to_left", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES =
            new configEntry<>("accessories", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> DOUBLE_HOTBAR =
            new configEntry<>("double_hotbar", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> BETTER_MOUNT_HUD =
            new configEntry<>("better_mount_hud", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES_ARROW =
            new configEntry<>("accessories_arrow", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES_CAPE =
            new configEntry<>("accessories_cape", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES_BACK =
            new configEntry<>("accessories_back", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES_WRIST =
            new configEntry<>("accessories_wrist", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES_BELT =
            new configEntry<>("accessories_belt", false,
                    Boolean::parseBoolean, Objects::toString);

    public static final configEntry<Boolean> ACCESSORIES_CHARM =
            new configEntry<>("accessories_charm", false,
                    Boolean::parseBoolean, Objects::toString);

    private static final List<ConfigValue> CONFIG_OPTIONS = List.of(
            ARMOR_HUD,
            DISABLE_ARMOR_BAR,
            POSITION,
            RTL,
            TRIM_EMPTY_SLOTS,
            ACCESSORIES,
            DOUBLE_HOTBAR,
            BETTER_MOUNT_HUD,
            ACCESSORIES_ARROW,
            ACCESSORIES_CAPE,
            ACCESSORIES_BACK,
            ACCESSORIES_WRIST,
            ACCESSORIES_BELT,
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
    }

    public void read(Properties properties) {
        for ( ConfigValue option : CONFIG_OPTIONS ) {
            option.deserialize(
                    properties.getProperty(option.getKey(), option.getDefaultSerialized())
            );
        }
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
