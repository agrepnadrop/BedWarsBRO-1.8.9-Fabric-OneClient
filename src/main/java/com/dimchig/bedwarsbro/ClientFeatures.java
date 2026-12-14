package com.dimchig.bedwarsbro;

import java.util.Arrays;
import com.dimchig.bedwarsbro.gui.GuiBedwarsBroSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

/** Native 1.8.9 client features replacing Forge keybind/event registration. */
public final class ClientFeatures {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static final BedWarsBroConfig CONFIG = new BedWarsBroConfig();
    private static KeyBinding overlayKey;
    private static KeyBinding settingsKey;
    private static boolean initialized;

    private ClientFeatures() {}

    public static void initialize() {
        if (initialized) return;
        CONFIG.load();
        overlayKey = new KeyBinding("BedwarsBro: Toggle status overlay",
                Keyboard.KEY_O, "BedwarsBro");
        settingsKey = new KeyBinding("BedwarsBro: Open settings",
                Keyboard.KEY_F8, "BedwarsBro");
        KeyBinding[] old = MC.gameSettings.keyBindings;
        MC.gameSettings.keyBindings = Arrays.copyOf(old, old.length + 2);
        MC.gameSettings.keyBindings[old.length] = overlayKey;
        MC.gameSettings.keyBindings[old.length + 1] = settingsKey;
        initialized = true;
    }

    public static void tick() {
        if (!initialized || MC.thePlayer == null) return;
        while (overlayKey.isPressed()) toggleOverlay();
        while (settingsKey.isPressed()) {
            MC.displayGuiScreen(new GuiBedwarsBroSettings());
        }
    }

    public static void toggleOverlay() {
        CONFIG.overlayEnabled = !CONFIG.overlayEnabled;
        CONFIG.save();
    }

    public static boolean isOverlayEnabled() {
        return initialized && CONFIG.overlayEnabled;
    }

    public static boolean isOverlayVisible() {
        return isOverlayEnabled() && MC.thePlayer != null;
    }

    public static String getOverlayText() {
        return "BedwarsBro 2.6 | OneClient port";
    }
}
