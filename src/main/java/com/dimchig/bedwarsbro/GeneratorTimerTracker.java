package com.dimchig.bedwarsbro;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

/** Reads the countdown holograms already rendered by the server; does not infer or alter game state. */
public final class GeneratorTimerTracker {
    private static int diamondSeconds = -1;
    private static int emeraldSeconds = -1;
    private static long lastScan;

    private GeneratorTimerTracker() {}

    public static void tick() {
        Minecraft mc = Minecraft.getMinecraft();
        if (!BedWarsMatchTracker.isActive() || mc.theWorld == null || mc.thePlayer == null) {
            diamondSeconds = emeraldSeconds = -1;
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastScan < 500L) return;
        lastScan = now;
        int diamond = -1;
        int emerald = -1;
        List<Entity> entities = mc.theWorld.getLoadedEntityList();
        for (Entity entity : entities) {
            if (!(entity instanceof EntityArmorStand)) continue;
            EntityArmorStand stand = (EntityArmorStand) entity;
            if (!stand.hasCustomName()) continue;
            String name = stand.getDisplayName().getFormattedText();
            String kind = name.toLowerCase();
            if (!kind.contains("генератор")) continue;
            boolean isDiamond = kind.contains("алмаз");
            boolean isEmerald = kind.contains("изумруд");
            if (!isDiamond && !isEmerald) continue;
            for (Entity nearby : entities) {
                if (!(nearby instanceof EntityArmorStand) || nearby == stand) continue;
                if (nearby.getDistanceSqToEntity(stand) > 9.0D) continue;
                EntityArmorStand timer = (EntityArmorStand) nearby;
                if (!timer.hasCustomName()) continue;
                String timerText = timer.getDisplayName().getFormattedText();
                if (!timerText.contains("через")) continue;
                int seconds = parseSeconds(timerText);
                if (seconds < 0) continue;
                if (isDiamond && (diamond < 0 || seconds < diamond)) diamond = seconds;
                if (isEmerald && (emerald < 0 || seconds < emerald)) emerald = seconds;
            }
        }
        diamondSeconds = diamond;
        emeraldSeconds = emerald;
    }

    private static int parseSeconds(String text) {
        String[] parts = text.split("§c");
        if (parts.length < 2) return -1;
        String number = parts[1].trim().split(" ")[0].replaceAll("[^0-9]", "");
        try { return Integer.parseInt(number); } catch (NumberFormatException ignored) { return -1; }
    }

    public static String getText() {
        if (!BedWarsMatchTracker.isActive()) return null;
        String d = diamondSeconds < 0 ? "—" : diamondSeconds + "s";
        String e = emeraldSeconds < 0 ? "—" : emeraldSeconds + "s";
        return "Gen D " + d + " | E " + e;
    }
}
