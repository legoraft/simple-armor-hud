package com.armorhud.config;

import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public class configScreen extends Screen {
    public Screen parent;
    private OptionsList list;

    public configScreen(Screen parent) {
        super(Component.translatable("config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();

        this.list = new OptionsList(this.minecraft, this.width, this.height, 32, this.height - 32, 25);

        OptionInstance<config.Position> armorPositionOptions = new OptionInstance<>(
                "config.armorposition",
                OptionInstance.noTooltip(),
                (component, value) -> value.getDisplayName(),
                new OptionInstance.Enum<>(List.of(config.Position.values()), null),
                config.POSITION.get(),
                config.POSITION::set
        );

        this.list.addSmall(new OptionInstance<?>[] {
                    OptionInstance.createBoolean("config.armorvisible", config.ARMOR_HUD.get(), config.ARMOR_HUD::set)
                }
        );

        this.list.addSmall(new OptionInstance<?>[] {
                    armorPositionOptions,
                    OptionInstance.createBoolean("config.righttoleft", config.RTL.get(), config.RTL::set),
                    OptionInstance.createBoolean("config.trimemptyslots", config.TRIM_EMPTY_SLOTS.get(), config.TRIM_EMPTY_SLOTS::set)
                }
        );

        this.list.addSmall(new OptionInstance<?>[] {
                    OptionInstance.createBoolean("config.accessories", config.ACCESSORIES.get(), config.ACCESSORIES::set),
                    OptionInstance.createBoolean("config.doublehotbar", config.DOUBLE_HOTBAR.get(), config.DOUBLE_HOTBAR::set),
                    OptionInstance.createBoolean("config.bettermounthud", config.BETTER_MOUNT_HUD.get(), config.BETTER_MOUNT_HUD::set)
                }
        );

        this.list.addSmall(new OptionInstance<?>[]{
                    OptionInstance.createBoolean("config.accessories.arrow", config.ACCESSORIES_ARROW.get(), config.ACCESSORIES_ARROW::set),
                    OptionInstance.createBoolean("config.accessories.cape", config.ACCESSORIES_CAPE.get(), config.ACCESSORIES_CAPE::set),
                    OptionInstance.createBoolean("config.accessories.back", config.ACCESSORIES_BACK.get(), config.ACCESSORIES_BACK::set),
                    OptionInstance.createBoolean("config.accessories.wrist", config.ACCESSORIES_WRIST.get(), config.ACCESSORIES_WRIST::set),
                    OptionInstance.createBoolean("config.accessories.belt", config.ACCESSORIES_BELT.get(), config.ACCESSORIES_BELT::set),
                    OptionInstance.createBoolean("config.accessories.charm", config.ACCESSORIES_CHARM.get(), config.ACCESSORIES_CHARM::set)
                }

        );

        this.addRenderableOnly(this.list);
        this.addWidget(this.list);

        this.addRenderableWidget(Button.builder(
                Component.translatable("config.done"),
                button -> this.onClose()
        ).bounds(
                this.width / 2 - 100,
                this.height - 27,
                200,
                20
        ).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font, this.title, this.width / 2, 12, 0xFFFFFF);
    }

    @Override
    public void onClose() {
        config.save();
        this.minecraft.setScreen(parent);
    }
}
