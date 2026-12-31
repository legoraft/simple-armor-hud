package com.armorhud.mixin.client;

//? if <=26.1
//import net.minecraft.client.gui.Gui;
//? if <=1.21.11
//import net.minecraft.client.gui.GuiGraphics;
//? if >=26.1
import net.minecraft.client.gui.GuiGraphicsExtractor;
//? if >=26.2
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

//? if >=26.2
@Mixin(Hud.class)
//? if <=26.1
//@Mixin(Gui.class)
public abstract class tooltipMixin {

    //? if <=1.21.11 {
    /*@ModifyVariable(method = "renderSelectedItemName", at = @At("STORE"), ordinal = 2)
    public int renderHeldItemTooltip(int k, GuiGraphics graphics) {
    *///?}
    //? if >=26.1 {
    @ModifyVariable(method = "extractSelectedItemName", at = @At("STORE"), ordinal = 2)
    public int renderHeldItemTooltip(int k, GuiGraphicsExtractor graphics) {
    //?}
        return graphics.guiHeight() - 62;
    }

}
