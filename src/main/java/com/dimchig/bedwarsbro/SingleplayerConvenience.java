package com.dimchig.bedwarsbro;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import org.lwjgl.input.Mouse;

/** Offline-only movement and hotbar conveniences ported from the recovered client. */
public final class SingleplayerConvenience {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static boolean autoSprint;
    private static boolean maxWool;
    private static boolean bedAutoTool;

    private SingleplayerConvenience() {}

    public static void setAutoSprint(boolean enabled) { autoSprint = MC.isSingleplayer() && enabled; }
    public static void setMaxWool(boolean enabled) { maxWool = MC.isSingleplayer() && enabled; }
    public static void setBedAutoTool(boolean enabled) { bedAutoTool = MC.isSingleplayer() && enabled; }

    public static void tick() {
        if (!MC.isSingleplayer() || MC.thePlayer == null || MC.theWorld == null) {
            autoSprint = false;
            maxWool = false;
            bedAutoTool = false;
            return;
        }
        EntityPlayerSP player = MC.thePlayer;
        if (autoSprint && player.moveForward > 0.0F && !player.isSneaking() && !player.isUsingItem()) {
            player.setSprinting(true);
        }
        if (maxWool) selectLargestWoolStack(player);
        if (bedAutoTool) selectBestBedTool(player);
    }

    private static void selectLargestWoolStack(EntityPlayerSP player) {
        ItemStack held = player.getHeldItem();
        if (held == null || held.getItem() != net.minecraft.item.Item.getItemFromBlock(Blocks.wool)
                || held.stackSize > 16) return;
        int bestSlot = player.inventory.currentItem;
        int bestCount = held.stackSize;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = player.inventory.getStackInSlot(slot);
            if (stack != null && stack.getItem() == net.minecraft.item.Item.getItemFromBlock(Blocks.wool)
                    && stack.stackSize > bestCount) {
                bestCount = stack.stackSize;
                bestSlot = slot;
            }
        }
        player.inventory.currentItem = bestSlot;
    }

    private static void selectBestBedTool(EntityPlayerSP player) {
        if (!Mouse.isButtonDown(0) || MC.objectMouseOver == null
                || MC.objectMouseOver.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) return;
        if (MC.theWorld.getBlockState(MC.objectMouseOver.getBlockPos()).getBlock() != Blocks.bed) return;
        int bestSlot = player.inventory.currentItem;
        float bestStrength = player.getHeldItem() == null ? 1.0F
                : player.getHeldItem().getStrVsBlock(Blocks.bed);
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = player.inventory.getStackInSlot(slot);
            if (stack == null) continue;
            float strength = stack.getStrVsBlock(Blocks.bed);
            if (strength > bestStrength) {
                bestStrength = strength;
                bestSlot = slot;
            }
        }
        player.inventory.currentItem = bestSlot;
    }
}
