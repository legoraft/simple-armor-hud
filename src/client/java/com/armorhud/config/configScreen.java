package com.armorhud.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.screens.OptionsSubScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class configScreen extends OptionsSubScreen {
    public Screen parent;
    private OptionsList list;

    public configScreen(Screen parent) {
        super(parent, Minecraft.getInstance().options, Component.translatable("config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();

        this.list = new OptionsList(this.minecraft, this.width, this.height, 32, this.height - 32, 25);

        this.list.addSmall(
                OptionInstance.createBoolean("config.armorvisible", config.ARMOR_HUD.get(), config.ARMOR_HUD::set),
                OptionInstance.createBoolean("config.disablearmorbar", config.DISABLE_ARMOR_BAR.get(), config.DISABLE_ARMOR_BAR::set)
        );
    }

    @Override
    public void onClose() {
        config.save();
        this.minecraft.setScreen(parent);
    }
}
