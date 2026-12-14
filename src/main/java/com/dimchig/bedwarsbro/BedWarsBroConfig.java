package com.dimchig.bedwarsbro;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;
import net.minecraft.client.Minecraft;

/** Small user config replacing the Forge Configuration dependency. */
public final class BedWarsBroConfig {
    private static final String FILE_NAME = "bedwarsbro.properties";
    public boolean overlayEnabled;
    public boolean sessionTimerEnabled = true;

    public void load() {
        File file = getFile();
        if (!file.isFile()) return;
        Properties values = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            values.load(in);
            overlayEnabled = Boolean.parseBoolean(values.getProperty("overlay.enabled", "false"));
            sessionTimerEnabled = Boolean.parseBoolean(values.getProperty("timer.session.enabled", "true"));
        } catch (Exception e) {
            BedWarsBroClient.LOGGER.warn("Could not read BedwarsBro config; using defaults.", e);
        }
    }

    public void save() {
        Properties values = new Properties();
        values.setProperty("overlay.enabled", Boolean.toString(overlayEnabled));
        values.setProperty("timer.session.enabled", Boolean.toString(sessionTimerEnabled));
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
