package com.dimchig.bedwarsbro;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;
import net.minecraft.client.Minecraft;

public final class BedWarsBroConfig {
    private static final String FILE_NAME = "bedwarsbro.properties";
    public boolean overlayEnabled;
    public boolean sessionTimerEnabled = true;
    public boolean matchTimerEnabled = true;
    public boolean generatorTimersEnabled = true;
    public boolean coordinatesEnabled = true;
    public boolean fpsEnabled = true;
    public boolean inventoryCounterEnabled = true;
    public boolean potionTrackerEnabled = true;
    public boolean eventFeedEnabled = true;
    public boolean woolWarningEnabled = true;
    public String rainbowPalette = "c6eabd";
    public String rainbowStyle = "";

    public void load() {
        File file = getFile();
        if (!file.isFile()) return;
        Properties values = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            values.load(in);
            overlayEnabled = Boolean.parseBoolean(values.getProperty("overlay.enabled", "false"));
            sessionTimerEnabled = Boolean.parseBoolean(values.getProperty("timer.session.enabled", "true"));
            matchTimerEnabled = Boolean.parseBoolean(values.getProperty("timer.match.enabled", "true"));
            generatorTimersEnabled = Boolean.parseBoolean(values.getProperty("timer.generators.enabled", "true"));
            coordinatesEnabled = Boolean.parseBoolean(values.getProperty("hud.coordinates.enabled", "true"));
            fpsEnabled = Boolean.parseBoolean(values.getProperty("hud.fps.enabled", "true"));
            inventoryCounterEnabled = Boolean.parseBoolean(values.getProperty("hud.inventory.enabled", "true"));
            potionTrackerEnabled = Boolean.parseBoolean(values.getProperty("hud.potions.enabled", "true"));
            eventFeedEnabled = Boolean.parseBoolean(values.getProperty("hud.events.enabled", "true"));
            woolWarningEnabled = Boolean.parseBoolean(values.getProperty("hud.woolwarning.enabled", "true"));
            rainbowPalette = values.getProperty("chat.rainbow.palette", "c6eabd");
            rainbowStyle = values.getProperty("chat.rainbow.style", "");
        } catch (Exception e) {
            BedWarsBroClient.LOGGER.warn("Could not read BedwarsBro config; using defaults.", e);
        }
    }

    public void save() {
        Properties values = new Properties();
        values.setProperty("overlay.enabled", Boolean.toString(overlayEnabled));
        values.setProperty("timer.session.enabled", Boolean.toString(sessionTimerEnabled));
        values.setProperty("timer.match.enabled", Boolean.toString(matchTimerEnabled));
        values.setProperty("timer.generators.enabled", Boolean.toString(generatorTimersEnabled));
        values.setProperty("hud.coordinates.enabled", Boolean.toString(coordinatesEnabled));
        values.setProperty("hud.fps.enabled", Boolean.toString(fpsEnabled));
        values.setProperty("hud.inventory.enabled", Boolean.toString(inventoryCounterEnabled));
        values.setProperty("hud.potions.enabled", Boolean.toString(potionTrackerEnabled));
        values.setProperty("hud.events.enabled", Boolean.toString(eventFeedEnabled));
        values.setProperty("hud.woolwarning.enabled", Boolean.toString(woolWarningEnabled));
        values.setProperty("chat.rainbow.palette", rainbowPalette);
        values.setProperty("chat.rainbow.style", rainbowStyle);
        try (FileOutputStream out = new FileOutputStream(getFile())) {
            values.store(out, "BedwarsBro client settings");
        } catch (Exception e) {
            BedWarsBroClient.LOGGER.warn("Could not save BedwarsBro config.", e);
        }
    }

    private File getFile() {
        return new File(Minecraft.getMinecraft().mcDataDir, FILE_NAME);
    }
}
