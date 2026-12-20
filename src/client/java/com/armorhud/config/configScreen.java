package com.armorhud.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

import javax.swing.text.html.Option;

public class configScreen extends OptionsSubScreen {
    public Screen parent;

    public configScreen(Screen parent) {
        super(parent, Minecraft.getInstance().options, Component.translatable("config.title"));
        this.parent = parent;
    }

    @Override
    protected void addOptions() {
        assert this.list != null;

        OptionInstance<config.Position> armorPositionOptions = new OptionInstance<>(
                "config.armorposition",
                OptionInstance.noTooltip(),
                (component, value) -> value.getDisplayName(),
                new OptionInstance.Enum<>(java.util.List.of(config.Position.values()), null),
                config.position,
                value -> config.position = value
        );

        this.list.addSmall(
                new StringWidget(
                        this.list.getRowWidth(), 20,
                        Component.translatable("config.header.general"),
                        Minecraft.getInstance().font
                ).alignCenter(),
                null
        );
        this.list.addSmall(
                OptionInstance.createBoolean("config.armorvisible", config.ARMOR_HUD, v -> config.ARMOR_HUD = v),
                OptionInstance.createBoolean("config.disablearmorbar", config.DISABLE_ARMOR_BAR, v -> config.DISABLE_ARMOR_BAR = v)
        );

        this.list.addSmall(
                new StringWidget(
                        this.list.getRowWidth(), 20,
                        Component.translatable("config.header.display"),
                        Minecraft.getInstance().font
                ).alignCenter(),
                null
        );
        this.list.addSmall(
                armorPositionOptions,
                OptionInstance.createBoolean("config.righttoleft", config.RTL, v -> config.RTL = v),
                OptionInstance.createBoolean("config.trimemptyslots", config.TRIM_EMPTY_SLOTS, v -> config.TRIM_EMPTY_SLOTS = v)
        );

        this.list.addSmall(
                new StringWidget(
                        this.list.getRowWidth(), 20,
                        Component.translatable("config.header.compatibility"),
                        Minecraft.getInstance().font
                ).alignCenter(),
                null
        );
        this.list.addSmall(
                OptionInstance.createBoolean("config.accessories", config.ACCESSORIES, v -> config.ACCESSORIES = v),
                OptionInstance.createBoolean("config.doublehotbar", config.DOUBLE_HOTBAR, v -> config.DOUBLE_HOTBAR = v),
                OptionInstance.createBoolean("config.bettermounthud", config.BETTER_MOUNT_HUD, v -> config.BETTER_MOUNT_HUD = v)
        );
    }

    @Override
    public void onClose() {
        config.save();
        this.minecraft.setScreen(parent);
    }
}
