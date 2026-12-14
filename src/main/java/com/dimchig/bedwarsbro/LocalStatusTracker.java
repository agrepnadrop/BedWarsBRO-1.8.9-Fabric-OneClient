package com.dimchig.bedwarsbro;

import net.minecraft.client.Minecraft;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

/** Local-player inventory and potion status; no remote player inspection. */
public final class LocalStatusTracker {
    private LocalStatusTracker() {}

    public static String getInventoryText() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return null;
        int diamonds = 0, emeralds = 0, wool = 0;
        for (ItemStack stack : mc.thePlayer.inventory.mainInventory) {
            if (stack == null) continue;
            if (stack.getItem() == Items.diamond) diamonds += stack.stackSize;
            else if (stack.getItem() == Items.emerald) emeralds += stack.stackSize;
            else if (stack.getItem().getUnlocalizedName().contains("cloth")) wool += stack.stackSize;
        }
        return "Items  D " + diamonds + " | E " + emeralds + " | Wool " + wool;
    }

    public static String getPotionText() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return null;
        StringBuilder text = new StringBuilder("Effects ");
        boolean found = false;
        for (Object value : mc.thePlayer.getActivePotionEffects()) {
            PotionEffect effect = (PotionEffect) value;
            int id = effect.getPotionID();
            if (id < 0 || id >= Potion.potionTypes.length || Potion.potionTypes[id] == null) continue;
            if (found) text.append(" | ");
            text.append(Potion.potionTypes[id].getName().replace("potion.", ""));
            if (effect.getAmplifier() > 0) text.append(" ").append(effect.getAmplifier() + 1);
            int seconds = Math.max(0, effect.getDuration() / 20);
            text.append(" ").append(seconds / 60).append(":").append(String.format("%02d", seconds % 60));
            found = true;
        }
        return found ? text.toString() : "Effects —";
    }
}