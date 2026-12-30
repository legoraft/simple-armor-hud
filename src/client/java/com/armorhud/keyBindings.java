package com.armorhud;

//? if <=1.21.11
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
//? if >=26.1
//import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.resources.Identifier;

public class keyBindings {

    public static KeyMapping armorHudToggle;
    public static KeyMapping numericDuraToggle;

    public static void registerKeys() {
        final KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("simple-armor-hud", "armorhud.toggles"));

        //? if <=1.21.11
        armorHudToggle = KeyBindingHelper.registerKeyBinding(new KeyMapping(
        //? if >=26.1
        //armorHudToggle = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.armorhud.armorvisible",
            InputConstants.UNKNOWN.getValue(),
            category
        ));

        //? if <=1.21.11
        numericDuraToggle = KeyBindingHelper.registerKeyBinding(new KeyMapping(
        //? if >=26.1
        //numericDuraToggle = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.armorhud.numericduravisible",
                InputConstants.UNKNOWN.getValue(),
                category
        ));
    }

}
