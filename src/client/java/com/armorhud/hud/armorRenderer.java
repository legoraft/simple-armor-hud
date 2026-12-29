package com.armorhud.hud;

import com.armorhud.armor.ArmorAccessor;
import com.armorhud.armorHud;
import com.armorhud.config.config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.Collections;
import java.util.List;

public class armorRenderer {
    public static void renderArmor(GuiGraphics graphics, Minecraft minecraft, int armorHeight, int startXPosition) {
        int scaledWidth = graphics.guiWidth();

        assert minecraft.player != null;
        ArmorAccessor armorAccessor = armorHud.getArmorAccessor();
        List<ItemStack> armorPieces = armorAccessor.getArmorPieces(minecraft.player);

        final int hungerWidth = 14; // Magic number to center 4 armor pieces
        final int armorWidth = 15;

//      If we trim empty slots, check all slots if they're empty
        int emptyArmorSlots = 0;
        if ( config.TRIM_EMPTY_SLOTS.get() ) {
            for ( ItemStack stack : armorPieces ) {
                if ( stack.isEmpty() ) {
                    emptyArmorSlots++;
                }
            }
        }

//      Magical starting positions
        float hungerX = scaledWidth / 2f + startXPosition;
        float x = hungerX + hungerWidth - (7 * emptyArmorSlots) + 2 - (armorWidth * 2);

//      Armor x position calculations
        if (config.RTL.get()) {
            if ( config.TRIM_EMPTY_SLOTS.get() ) {
                x -= (float) (( (float) armorWidth / 2 ) + 0.5);
            }

            Collections.reverse(armorPieces);

            for ( ItemStack armor : armorPieces ) {
                if ( config.TRIM_EMPTY_SLOTS.get() && armor.isEmpty() ) continue;

                x -= armorWidth;
                renderArmorPiece(graphics, minecraft, minecraft.player, x, armorHeight, armor);
            }
        } else {
            if ( config.TRIM_EMPTY_SLOTS.get() ) {
                x += ( (float) hungerWidth / 2 );
            }

            for ( ItemStack armor : armorPieces ) {
                if (config.TRIM_EMPTY_SLOTS.get() && armor.isEmpty()) continue;

                x -= armorWidth;
                renderArmorPiece(graphics, minecraft, minecraft.player, x, armorHeight, armor);
            }
        }
    }

    public static void renderArmorPiece(GuiGraphics graphics, Minecraft minecraft, Player player, float x, float y, ItemStack stack) {
        if ( stack.isEmpty() ) return;

        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 0);

        graphics.renderItem(player, stack, 0, 0, 1);

        graphics.renderItemDecorations(minecraft.font, stack, 0,0);
        graphics.pose().popPose();
    }
}