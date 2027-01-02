package com.armorhud.armor;

import net.fabricmc.loader.api.FabricLoader;

public class ArmorIntegrations {
    static FabricLoader loader = FabricLoader.getInstance();

    public static void register(CombinedArmorAccessor accessor) {
        //? if >= 26.1 {
        if (loader.isModLoaded("trinkets_updated")) {
            accessor.addAccessor(new TrinketsArmorAccessor());
        }
        //?}
    }
}
