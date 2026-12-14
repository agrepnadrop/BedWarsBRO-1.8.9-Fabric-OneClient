package com.dimchig.bedwarsbro;

import net.fabricmc.api.ClientModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Fabric/Ornithe client entrypoint. Forge bootstrap and event registration
 * are intentionally replaced by loader-native initialization during the port.
 */
public final class BedWarsBroClient implements ClientModInitializer {
    public static final String MOD_ID = "bedwarsbro";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("BedwarsBro 2.6 port bootstrap loaded.");
    }
}
