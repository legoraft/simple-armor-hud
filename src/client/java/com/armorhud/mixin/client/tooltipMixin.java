package com.armorhud.mixin.client;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Gui.class)

public abstract class tooltipMixin {

    @ModifyVariable(method = "renderSelectedItemName", at = @At("STORE"), ordinal = 2)
    public int renderHeldItemTooltip(int k, GuiGraphics graphics) {
        return graphics.guiHeight() - 62;
    }

}
