package com.armorhud.armor;

import net.fabricmc.loader.api.FabricLoader;

public class ArmorIntegrations {
    public static void register(CombinedArmorAccessor armorAccessor) {
        if ( FabricLoader.getInstance().isModLoaded("accessories") ) {
//            armorAccessor.addAccessor(new AccessoriesArmorAccessor());
        }
    }
}
