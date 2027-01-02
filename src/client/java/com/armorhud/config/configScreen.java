package com.armorhud.config;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
//? if <= 1.21.10
//import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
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
                config.POSITION.get(),
                config.POSITION::set
        );

        OptionInstance<config.DurabilityFormat> advancedDurabilityOptions = new OptionInstance<>(
                "config.advanceddurability",
                OptionInstance.noTooltip(),
                (component, value) -> value.getDisplayName(),
                new OptionInstance.Enum<>(java.util.List.of(config.DurabilityFormat.values()), null),
                config.ADVANCED_DURABILITY.get(),
                config.ADVANCED_DURABILITY::set
        );

        //$ header_swap '"config.header.general"' {
        this.list.addHeader(Component.translatable("config.header.general"));
        //$}

        this.list.addSmall(
                OptionInstance.createBoolean("config.armorvisible", config.ARMOR_HUD.get(), config.ARMOR_HUD::set),
                OptionInstance.createBoolean("config.disablearmorbar", config.DISABLE_ARMOR_BAR.get(), config.DISABLE_ARMOR_BAR::set)
        );

        //$ header_swap '"config.header.display"' {
        this.list.addHeader(Component.translatable("config.header.display"));
        //$}

        this.list.addSmall(
                armorPositionOptions,
                advancedDurabilityOptions,
                OptionInstance.createBoolean("config.righttoleft", config.RTL.get(), config.RTL::set),
                OptionInstance.createBoolean("config.trimemptyslots", config.TRIM_EMPTY_SLOTS.get(), config.TRIM_EMPTY_SLOTS::set)
        );

        //$ header_swap '"config.header.compatibility"' {
        this.list.addHeader(Component.translatable("config.header.compatibility"));
        //$}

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
