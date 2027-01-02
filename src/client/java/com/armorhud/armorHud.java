package com.armorhud;

import com.armorhud.armor.ArmorAccessor;
import com.armorhud.armor.ArmorIntegrations;
import com.armorhud.armor.CombinedArmorAccessor;
import com.armorhud.armor.VanillaArmorAccessor;
import com.armorhud.config.config;
import com.armorhud.util.armorHudRegistries;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Collectors;

public class armorHud implements ClientModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger("simple-armor-hud");
    public static final config CONFIG = new config();
    private static CombinedArmorAccessor armorAccessor;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Simple Armor Hud loaded!");
        armorAccessor = new CombinedArmorAccessor();
        armorAccessor.addAccessor(new VanillaArmorAccessor());

        ArmorIntegrations.register(armorAccessor);

        CONFIG.load();
        armorHudRegistries.registerArmorHud();
        handleKeys();

        String accessorNames = armorAccessor.getAccessors().stream()
                .map(ArmorAccessor::getName)
                .collect(Collectors.joining(", "));

        LOGGER.info("Loaded armorAccessors: [ {} ]",
                accessorNames.isEmpty() ? "none" : accessorNames);
    }

    public void handleKeys() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (keyBindings.armorHudToggle.consumeClick()) {
                config.ARMOR_HUD.set(!config.ARMOR_HUD.get());
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (keyBindings.numericDuraToggle.consumeClick() && config.ADVANCED_DURABILITY.get() != config.DurabilityFormat.NONE) {
                config.ADVANCED_DURABILITY_ENABLED.set(!config.ADVANCED_DURABILITY_ENABLED.get());
            }
        });

    }

    public static ArmorAccessor getArmorAccessor() {
        return armorAccessor;
    }
}
