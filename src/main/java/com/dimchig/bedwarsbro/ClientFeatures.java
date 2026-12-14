package com.dimchig.bedwarsbro;

import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

/**
 * Loader-neutral client feature layer. Forge's ClientRegistry and event bus
 * are replaced with a vanilla 1.8.9 key binding registered in GameSettings
 * and a tick callback supplied by the mixin adapter.
 */
public final class ClientFeatures {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static KeyBinding overlayKey;
    private static boolean overlayVisible;
    private static boolean initialized;

    private ClientFeatures() {}

    public static void initialize() {
        if (initialized) return;
        overlayKey = new KeyBinding("BedwarsBro: Toggle status overlay",
                Keyboard.KEY_O, "BedwarsBro");
        KeyBinding[] old = MC.gameSettings.keyBindings;
        MC.gameSettings.keyBindings = Arrays.copyOf(old, old.length + 1);
        MC.gameSettings.keyBindings[old.length] = overlayKey;
        initialized = true;
    }

    public static void tick() {
        if (!initialized || MC.thePlayer == null) return;
        while (overlayKey.isPressed()) {
            overlayVisible = !overlayVisible;
        }
    }

    public static boolean isOverlayVisible() {
        return initialized && overlayVisible && MC.thePlayer != null;
    }

    public static String getOverlayText() {
        return "BedwarsBro 2.6 | OneClient port";
    }
}
