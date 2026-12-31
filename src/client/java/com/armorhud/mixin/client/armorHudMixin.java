package com.armorhud.mixin.client;

import com.armorhud.armorHud;
import com.armorhud.config.config;
import com.armorhud.hud.armorPlacement;
//? if <=26.3
//import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
//? if <=26.1
//import net.minecraft.client.gui.Gui;
//? if <=1.21.11
//import net.minecraft.client.gui.GuiGraphics;
//? if >=26.1
import net.minecraft.client.gui.GuiGraphicsExtractor;
//? if >=26.2
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26.2
@Mixin(Hud.class)
//? if <=26.1
//@Mixin(Gui.class)
public abstract class armorHudMixin {

	@Shadow @Final private Minecraft minecraft;
	@Unique boolean initialized;

	//? if <=1.21.11
	//@Inject(at = @At("TAIL"), method = "renderItemHotbar")
	//? if >=26.1
	@Inject(at = @At("TAIL"), method = "extractItemHotbar")
	//? if <=1.21.11
	//private void renderHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
	//? if <=26.3 >1.21.11
	//private void renderHud(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
	//? else if >=26.4
	private void renderHud(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		if( !config.ARMOR_HUD.get() ) { return; }

		assert minecraft.player != null;

        if ( !initialized ) {
            armorHud.getArmorAccessor().initialize(minecraft.player);
            initialized = true;
        }

		armorPlacement.place(graphics, minecraft);
	}
}
