package com.dimchig.bedwarsbro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;

/** Persistent local name lists; no player scanning, invitations or automatic chat actions. */
public final class LocalNameLists {
    private LocalNameLists() {}

    private static File file(boolean friends) {
        return new File(Minecraft.getMinecraft().mcDataDir, friends
                ? "bedwarsbro-friends.txt" : "bedwarsbro-muted-names.txt");
    }

    public static synchronized List<String> list(boolean friends) {
        File file = file(friends);
        if (!file.isFile()) return Collections.emptyList();
        List<String> result = new ArrayList<String>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String name = line.trim();
                if (!name.isEmpty() && !result.contains(name)) result.add(name);
            }
        } catch (IOException e) {
            BedWarsBroClient.LOGGER.warn("Could not read local name list", e);
        }
        return result;
    }

    public static synchronized boolean add(boolean friends, String rawName) {
        String name = normalize(rawName, !friends);
        if (name == null) return false;
        List<String> names = new ArrayList<String>(list(friends));
        for (String existing : names) if (existing.equalsIgnoreCase(name)) return false;
        names.add(name);
        return save(friends, names);
    }

    public static synchronized boolean remove(boolean friends, String rawName) {
        String name = normalize(rawName, !friends);
        if (name == null) return false;
        List<String> names = new ArrayList<String>(list(friends));
        boolean removed = false;
        for (int i = names.size() - 1; i >= 0; i--) {
            if (names.get(i).equalsIgnoreCase(name)) {
                names.remove(i);
                removed = true;
            }
        }
        return removed && save(friends, names);
    }

    private static String normalize(String value, boolean allowWildcard) {
        if (value == null) return null;
        String name = value.trim();
        if (allowWildcard && name.matches("[A-Za-z0-9_]{1,16}\\*")) return name;
        return name.matches("[A-Za-z0-9_]{1,16}") ? name : null;
    }

    private static boolean save(boolean friends, List<String> names) {
        File file = file(friends);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) return false;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String name : names) {
                writer.write(name);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            BedWarsBroClient.LOGGER.warn("Could not save local name list", e);
            return false;
        }
    }
}
