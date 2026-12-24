package com.armorhud.config;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public class configScreen extends OptionsSubScreen {
    private final Screen parent;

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
                config.POSITION.get(),
                config.POSITION::set
        );

        OptionInstance<config.NumFormat> numericFormatOptions = new OptionInstance<>(
                "config.numericformat",
                OptionInstance.noTooltip(),
                (component, value) -> value.getDisplayName(),
                new OptionInstance.Enum<>(java.util.List.of(config.NumFormat.values()), null),
                config.NUMERIC_FORMAT.get(),
                config.NUMERIC_FORMAT::set
        );

        this.list.addHeader(Component.translatable("config.header.general"));
        this.list.addSmall(
                OptionInstance.createBoolean("config.armorvisible", config.ARMOR_HUD.get(), config.ARMOR_HUD::set),
                OptionInstance.createBoolean("config.disablearmorbar", config.DISABLE_ARMOR_BAR.get(), config.DISABLE_ARMOR_BAR::set)
        );

        this.list.addHeader(Component.translatable("config.header.display"));
        this.list.addSmall(
                armorPositionOptions,
                OptionInstance.createBoolean("config.righttoleft", config.RTL.get(), config.RTL::set),
                OptionInstance.createBoolean("config.trimemptyslots", config.TRIM_EMPTY_SLOTS.get(), config.TRIM_EMPTY_SLOTS::set),
                OptionInstance.createBoolean("config.numericdurability", config.NUMERIC_DURABILITY.get(), config.NUMERIC_DURABILITY::set),
                numericFormatOptions
        );

        this.list.addHeader(Component.translatable("config.header.compatibility"));
        this.list.addSmall(
                OptionInstance.createBoolean("config.doublehotbar", config.DOUBLE_HOTBAR.get(), config.DOUBLE_HOTBAR::set),
                OptionInstance.createBoolean("config.bettermounthud", config.BETTER_MOUNT_HUD.get(), config.BETTER_MOUNT_HUD::set)
        );
    }

    @Override
    public void onClose() {
        config.save();
        this.minecraft.setScreenAndShow(this.parent);
    }
}
