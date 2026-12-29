package com.armorhud.mixin.client;

import com.armorhud.config.config;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)

public abstract class inGameHudMixin {

    @Inject(method = "renderPlayerHealth", at= @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V"), cancellable = true)
    private void checkArmor(GuiGraphics guiGraphics, CallbackInfo ci) {
        if (config.DISABLE_ARMOR_BAR.get()) {
            ci.cancel();
        }
    }

}
