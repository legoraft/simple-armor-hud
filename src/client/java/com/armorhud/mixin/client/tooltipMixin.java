package com.armorhud.mixin.client;

//? if <=26.1
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
//? if >=26.2
//import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

//? if >=26.2
//@Mixin(Hud.class)
//? if <=26.1
@Mixin(Gui.class)
public abstract class tooltipMixin {

    @ModifyVariable(method = "extractSelectedItemName", at = @At("STORE"), ordinal = 2)
    public int renderHeldItemTooltip(int k, GuiGraphicsExtractor context) {
        return context.guiHeight() - 62;
    }

}
