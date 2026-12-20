package com.armorhud;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;

public class keyBindings {

    public static KeyMapping armorHudToggle;

    public static void registerKeys() {
        armorHudToggle = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.armorhud.armorvisible",
                InputConstants.UNKNOWN.getValue(),
                "category.armorhud.toggles"
        ));
    }

}
