package com.udu3324.poinpow.utils;

import com.udu3324.poinpow.Poinpow;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.inventory.Slot;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

import java.util.concurrent.atomic.AtomicBoolean;

public class BlockChestAds {
    public static String name = "block_chest_ads";
    public static String description = "This removes the ads in the compass server listing.";
    public static AtomicBoolean toggled = new AtomicBoolean(true);

    public static void check(Slot slot) {
        // return false if toggled off
        if (!toggled.get()) return;

        // return if not on minehut
        if (!Poinpow.onMinehut) return;

        if (slot.getItem().getHoverName().toString().contains("ᴀᴅ")) {
            ItemStack item = Items.STAINED_GLASS_PANE.get(DyeColor.BLACK).getDefaultInstance();
            item.set(DataComponents.CUSTOM_NAME, Component.literal("Server Advertisement").toFlatList(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withBold(true).withItalic(false)).getFirst());
            item.set(DataComponents.LORE, new ItemLore(Component.literal("Blocked by Poinpow").toFlatList(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))));
            slot.set(item);
        }
    }

}
