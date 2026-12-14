package com.dimchig.bedwarsbro;

import java.util.Arrays;
import com.dimchig.bedwarsbro.gui.GuiBedwarsBroSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public final class ClientFeatures {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static final BedWarsBroConfig CONFIG = new BedWarsBroConfig();
    private static KeyBinding overlayKey;
    private static KeyBinding settingsKey;
    private static Object timerWorld;
    private static long timerStartedAt;
    private static boolean initialized;

    private ClientFeatures() {}

    public static void initialize() {
        if (initialized) return;
        CONFIG.load();
        overlayKey = new KeyBinding("BedwarsBro: Toggle status overlay", Keyboard.KEY_O, "BedwarsBro");
        settingsKey = new KeyBinding("BedwarsBro: Open settings", Keyboard.KEY_F8, "BedwarsBro");
        KeyBinding[] old = MC.gameSettings.keyBindings;
        MC.gameSettings.keyBindings = Arrays.copyOf(old, old.length + 2);
        MC.gameSettings.keyBindings[old.length] = overlayKey;
        MC.gameSettings.keyBindings[old.length + 1] = settingsKey;
        initialized = true;
    }

    public static void tick() {
        MatchEventFeed.tick();
        if (!initialized) return;
        if (MC.theWorld != timerWorld) {
            timerWorld = MC.theWorld;
            timerStartedAt = MC.theWorld == null ? 0L : System.currentTimeMillis();
        }
        BedWarsMatchTracker.tick();
        GeneratorTimerTracker.tick();
        SingleplayerAssist.tick();
        SingleplayerConvenience.tick();
        if (MC.thePlayer == null) return;
        while (overlayKey.isPressed()) toggleOverlay();
        while (settingsKey.isPressed()) MC.displayGuiScreen(new GuiBedwarsBroSettings());
    }

    public static void toggleOverlay() { CONFIG.overlayEnabled = !CONFIG.overlayEnabled; CONFIG.save(); }
    public static void toggleSessionTimer() { CONFIG.sessionTimerEnabled = !CONFIG.sessionTimerEnabled; CONFIG.save(); }
    public static void toggleMatchTimer() { CONFIG.matchTimerEnabled = !CONFIG.matchTimerEnabled; CONFIG.save(); }
    public static void toggleGeneratorTimers() { CONFIG.generatorTimersEnabled = !CONFIG.generatorTimersEnabled; CONFIG.save(); }
    public static void toggleCoordinates() { CONFIG.coordinatesEnabled = !CONFIG.coordinatesEnabled; CONFIG.save(); }
    public static void toggleFps() { CONFIG.fpsEnabled = !CONFIG.fpsEnabled; CONFIG.save(); }
    public static void toggleInventoryCounter() { CONFIG.inventoryCounterEnabled = !CONFIG.inventoryCounterEnabled; CONFIG.save(); }
    public static void togglePotionTracker() { CONFIG.potionTrackerEnabled = !CONFIG.potionTrackerEnabled; CONFIG.save(); }
    public static void toggleEventFeed() { CONFIG.eventFeedEnabled = !CONFIG.eventFeedEnabled; CONFIG.save(); }
    public static void toggleWoolWarning() { CONFIG.woolWarningEnabled = !CONFIG.woolWarningEnabled; CONFIG.save(); }

    public static String getRainbowPalette() { return CONFIG.rainbowPalette; }
    public static String getRainbowStyle() { return CONFIG.rainbowStyle; }
    public static void setRainbowPalette(String palette, String style) {
        CONFIG.rainbowPalette = palette;
        CONFIG.rainbowStyle = style;
        CONFIG.save();
    }

    public static boolean isOverlayEnabled() { return initialized && CONFIG.overlayEnabled; }
    public static boolean isSessionTimerEnabled() { return initialized && CONFIG.sessionTimerEnabled; }
    public static boolean isMatchTimerEnabled() { return initialized && CONFIG.matchTimerEnabled; }
    public static boolean isGeneratorTimersEnabled() { return initialized && CONFIG.generatorTimersEnabled; }
    public static boolean isCoordinatesEnabled() { return initialized && CONFIG.coordinatesEnabled; }
    public static boolean isFpsEnabled() { return initialized && CONFIG.fpsEnabled; }
    public static boolean isInventoryCounterEnabled() { return initialized && CONFIG.inventoryCounterEnabled; }
    public static boolean isPotionTrackerEnabled() { return initialized && CONFIG.potionTrackerEnabled; }
    public static boolean isEventFeedEnabled() { return initialized && CONFIG.eventFeedEnabled; }
    public static boolean isWoolWarningEnabled() { return initialized && CONFIG.woolWarningEnabled; }
    public static boolean isOverlayVisible() { return isOverlayEnabled() && MC.thePlayer != null; }

    public static String[] getSingleplayerBedScanLines() { return SingleplayerAssist.getBedScanLines(); }
    public static boolean isSingleplayerAssistActive() { return SingleplayerAssist.isActive(); }

    public static String getOverlayText() { return "BedwarsBro 2.6 | OneClient port"; }

    /** Warns only about the local player's own wool stack. */
    public static String getWoolWarningText() {
        if (!isWoolWarningEnabled() || MC.thePlayer == null || !BedWarsMatchTracker.isActive()) return null;
        if (MC.thePlayer.rotationPitch < 60.0F) return null;
        net.minecraft.item.ItemStack held = MC.thePlayer.getHeldItem();
        if (held == null || held.getItem() != net.minecraft.item.Item.getItemFromBlock(net.minecraft.init.Blocks.wool)) return null;
        return held.stackSize <= 10 ? "" + held.stackSize : null;
    }

    public static String getSessionTimerText() {
        if (!isSessionTimerEnabled() || timerStartedAt == 0L || MC.thePlayer == null) return null;
        long seconds = Math.max(0L, (System.currentTimeMillis() - timerStartedAt) / 1000L);
        return String.format("Session %d:%02d", seconds / 60L, seconds % 60L);
    }

    public static String getMatchTimerText() {
        return isMatchTimerEnabled() ? BedWarsMatchTracker.getElapsedText() : null;
    }

    public static String getGeneratorTimersText() {
        return isGeneratorTimersEnabled() ? GeneratorTimerTracker.getText() : null;
    }

    public static String getCoordinatesText() {
        if (!isCoordinatesEnabled() || MC.thePlayer == null) return null;
        return String.format("XYZ %.1f / %.1f / %.1f",
                MC.thePlayer.posX, MC.thePlayer.getEntityBoundingBox().minY, MC.thePlayer.posZ);
    }

    public static String getInventoryText() { return isInventoryCounterEnabled() ? LocalStatusTracker.getInventoryText() : null; }
    public static String getPotionText() { return isPotionTrackerEnabled() ? LocalStatusTracker.getPotionText() : null; }
    public static String[] getEventFeedLines() { return isEventFeedEnabled() ? MatchEventFeed.getLines() : new String[0]; }
    public static void onChatMessage(String message) { MatchEventFeed.onChat(message); }

    public static String getFpsText() {
        return isFpsEnabled() && MC.thePlayer != null ? "FPS " + Minecraft.getDebugFPS() : null;
    }
}
