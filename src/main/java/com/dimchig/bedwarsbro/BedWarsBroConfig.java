package com.dimchig.bedwarsbro;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;
import net.minecraft.client.Minecraft;

/** Small, crash-safe user config replacing the Forge Configuration dependency. */
public final class BedWarsBroConfig {
    private static final String FILE_NAME = "bedwarsbro.properties";
    public boolean overlayEnabled = false;

    public void load() {
        File file = getFile();
        if (!file.isFile()) return;
        Properties values = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            values.load(in);
            overlayEnabled = Boolean.parseBoolean(values.getProperty("overlay.enabled", "false"));
        } catch (Exception e) {
            BedWarsBroClient.LOGGER.warn("Could not read BedwarsBro config; using defaults.", e);
        }
    }

    public void save() {
        File file = getFile();
        Properties values = new Properties();
        values.setProperty("overlay.enabled", Boolean.toString(overlayEnabled));
        try (FileOutputStream out = new FileOutputStream(file)) {
            values.store(out, "BedwarsBro client settings");
        } catch (Exception e) {
            BedWarsBroClient.LOGGER.warn("Could not save BedwarsBro config.", e);
        }
    }

    private File getFile() {
        return new File(Minecraft.getMinecraft().mcDataDir, FILE_NAME);
    }
}
