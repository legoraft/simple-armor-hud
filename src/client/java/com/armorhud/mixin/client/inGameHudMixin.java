package com.armorhud.mixin.client;

import com.armorhud.config.config;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)

public abstract class inGameHudMixin {

    @Inject(method = "renderArmor", at=@At("HEAD"), cancellable = true)
    private static void checkArmor(GuiGraphics graphics, Player player, int i, int j, int k, int l, CallbackInfo ci) {
        if (config.DISABLE_ARMOR_BAR.get()) {
            ci.cancel();
        }
    }

}
