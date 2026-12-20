package com.armorhud.armor;

import com.armorhud.armorHud;
import io.wispforest.accessories.api.AccessoriesCapability;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class AccessoriesArmorAccessor implements ArmorAccessor {
    @Override
    public String getName() {
        return "Accessories";
    }

    @Override
    public List<ItemStack> getArmorPieces(LocalPlayer player) {
        List<ItemStack> accessoriesList = new ArrayList<>();
        AccessoriesCapability capability = AccessoriesCapability.get(player);

        if ( capability == null ) { return accessoriesList; }

        capability.getAllEquipped().forEach(entry ->
                accessoriesList.add(entry.stack()));

        return accessoriesList;
    }
}