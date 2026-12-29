/*package com.armorhud.armor;

import com.armorhud.armorHud;
import com.armorhud.config.config;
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

        if ( capability == null || !config.ACCESSORIES.get() ) { return accessoriesList; }

        capability.getAllEquipped().forEach(entry -> {
            String slotName = entry.reference().slotName();

            switch ( slotName ) {
                case "arrow":
                    if ( config.ACCESSORIES_ARROW.get() ) { accessoriesList.add(entry.stack()); }
                    break;
                case "cape":
                    if ( config.ACCESSORIES_CAPE.get() ) { accessoriesList.add(entry.stack()); }
                    break;
                case "back":
                    if ( config.ACCESSORIES_BACK.get() ) { accessoriesList.add(entry.stack()); }
                    break;
                case "wrist":
                    if ( config.ACCESSORIES_WRIST.get() ) { accessoriesList.add(entry.stack()); }
                    break;
                case "belt":
                    if ( config.ACCESSORIES_BELT.get() ) { accessoriesList.add(entry.stack()); }
                    break;
                case "charm":
                    if ( config.ACCESSORIES_CHARM.get() ) { accessoriesList.add(entry.stack()); }
                    break;
            }
        });

        return accessoriesList;
    }
}

 */