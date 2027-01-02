package com.armorhud.armor;

import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class TrinketsArmorAccessor implements ArmorAccessor {
    @Override
    public String getName() {
        return "Trinkets";
    }

    @Override
    public List<ItemStack> getArmorPieces(LocalPlayer player) {
        List<ItemStack> trinketsList = new ArrayList<>();
        TrinketAttachment attachment = TrinketsApi.getAttachment(player);

        if ( attachment == null) {
            return trinketsList;
        }

        trinketsList = TrinketsApi.getAttachment(player)
                .allEquipped(false)
                .stream()
                .map(TrinketSlotAccess::get)
                .toList();

        return trinketsList;
    }
}
