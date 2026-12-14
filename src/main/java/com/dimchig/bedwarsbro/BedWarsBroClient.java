package com.dimchig.bedwarsbro;

import net.fabricmc.api.ClientModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Fabric/Ornithe client entrypoint for the BedwarsBro migration. */
public final class BedWarsBroClient implements ClientModInitializer {
    public static final String MOD_ID = "bedwarsbro";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
    private static boolean initialized;

    @Override
    public void onInitializeClient() {
        LOGGER.info("BedwarsBro Fabric adapter loaded; awaiting Minecraft startup.");
    }

    /** Called by the Minecraft startup mixin after client settings are available. */
    public static void onGameReady() {
        if (initialized) return;
        ClientFeatures.initialize();
        initialized = true;
        LOGGER.info("BedwarsBro client features initialized.");
    }

    public static boolean isInitialized() {
        return initialized;
    }

    public static void tick() {
        if (initialized) ClientFeatures.tick();
    }
}
