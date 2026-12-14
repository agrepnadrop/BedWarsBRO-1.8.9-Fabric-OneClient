package com.dimchig.bedwarsbro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

/** Offline-only training helpers. Both features hard-disable outside an integrated singleplayer world. */
public final class SingleplayerAssist {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static final int BED_SCAN_RADIUS = 24;
    private static final long BED_SCAN_INTERVAL_MS = 750L;
    private static boolean godbridgeEnabled;
    private static boolean bedScanEnabled;
    private static long lastScanAt;
    private static final List<BedMark> BEDS = new ArrayList<BedMark>();

    private SingleplayerAssist() {}

    public static boolean isActive() { return godbridgeEnabled || bedScanEnabled; }

    public static void setGodbridgeEnabled(boolean enabled) {
        if (!MC.isSingleplayer()) { godbridgeEnabled = false; return; }
        godbridgeEnabled = enabled;
    }

    public static void setBedScanEnabled(boolean enabled) {
        if (!MC.isSingleplayer()) { bedScanEnabled = false; BEDS.clear(); return; }
        bedScanEnabled = enabled;
        if (!enabled) BEDS.clear();
        lastScanAt = 0L;
    }

    public static void tick() {
        if (!MC.isSingleplayer() || MC.theWorld == null || MC.thePlayer == null) {
            godbridgeEnabled = false;
            bedScanEnabled = false;
            BEDS.clear();
            return;
        }
        if (godbridgeEnabled) updateGodbridgeAngle(MC.thePlayer);
        if (bedScanEnabled && System.currentTimeMillis() - lastScanAt >= BED_SCAN_INTERVAL_MS) {
            scanNearbyBeds();
            lastScanAt = System.currentTimeMillis();
        }
    }

    private static void updateGodbridgeAngle(EntityPlayerSP player) {
        float[] diagonals = {45.0F, 135.0F, -135.0F, -45.0F};
        float targetYaw = diagonals[0];
        float smallest = Float.MAX_VALUE;
        for (float angle : diagonals) {
            float difference = Math.abs(MathHelper.wrapAngleTo180_float(angle - player.rotationYaw));
            if (difference < smallest) { smallest = difference; targetYaw = angle; }
        }
        float yawDelta = MathHelper.wrapAngleTo180_float(targetYaw - player.rotationYaw);
        player.rotationYaw += clamp(yawDelta, -7.5F, 7.5F);
        player.rotationPitch += clamp(75.0F - player.rotationPitch, -5.0F, 5.0F);
        player.prevRotationYaw = player.rotationYaw;
        player.prevRotationPitch = player.rotationPitch;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static void scanNearbyBeds() {
        BEDS.clear();
        EntityPlayerSP player = MC.thePlayer;
        int px = MathHelper.floor_double(player.posX);
        int py = MathHelper.floor_double(player.posY);
        int pz = MathHelper.floor_double(player.posZ);
        for (int x = px - BED_SCAN_RADIUS; x <= px + BED_SCAN_RADIUS; x++) {
            for (int z = pz - BED_SCAN_RADIUS; z <= pz + BED_SCAN_RADIUS; z++) {
                for (int y = py - 8; y <= py + 8; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    if (MC.theWorld.getBlockState(pos).getBlock() == Blocks.bed) {
                        double dx = x + 0.5D - player.posX;
                        double dy = y + 0.5D - player.posY;
                        double dz = z + 0.5D - player.posZ;
                        BEDS.add(new BedMark(pos, Math.sqrt(dx * dx + dy * dy + dz * dz)));
                    }
                }
            }
        }
        Collections.sort(BEDS, new Comparator<BedMark>() {
            @Override public int compare(BedMark a, BedMark b) {
                return Double.compare(a.distance, b.distance);
            }
        });
    }

    public static String[] getBedScanLines() {
        if (!bedScanEnabled || !MC.isSingleplayer() || BEDS.isEmpty()) return new String[0];
        int count = Math.min(3, BEDS.size());
        String[] lines = new String[count + 1];
        lines[0] = "Bed scan: " + BEDS.size() + " bed block(s) nearby";
        for (int i = 0; i < count; i++) {
            BedMark bed = BEDS.get(i);
            lines[i + 1] = String.format("Bed %d: %d %d %d (%.1fm)", i + 1,
                    bed.pos.getX(), bed.pos.getY(), bed.pos.getZ(), bed.distance);
        }
        return lines;
    }

    private static final class BedMark {
        final BlockPos pos;
        final double distance;
        BedMark(BlockPos pos, double distance) { this.pos = pos; this.distance = distance; }
    }
}
