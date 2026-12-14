package com.dimchig.bedwarsbro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;

/** Persistent purchase history based solely on the local player's visible shop confirmation chat. */
public final class PurchaseHistoryTracker {
    private static final Pattern PURCHASE = Pattern.compile("Вы купили\\s+(.+?)\\s+x(\\d+)", Pattern.CASE_INSENSITIVE);
    private static final Map<String, Stats> ITEMS = new LinkedHashMap<String, Stats>();
    private static final File FILE = new File(Minecraft.getMinecraft().mcDataDir, "bedwarsbro-shop-history.txt");
    private static int games;
    private static boolean loaded;
    private PurchaseHistoryTracker() {}

    private static synchronized void load() {
        if (loaded) return;
        loaded = true;
        if (!FILE.isFile()) return;
        try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(FILE), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split("\\t", -1);
                if (p.length == 1 && p[0].startsWith("GAMES=")) { games = Math.max(0, Integer.parseInt(p[0].substring(6))); continue; }
                if (p.length == 3) {
                    String name = p[0].replace("%09", "\\t");
                    int count = Integer.parseInt(p[1]);
                    int buys = Integer.parseInt(p[2]);
                    if (count >= 0 && buys >= 0) ITEMS.put(name, new Stats(count, buys));
                }
            }
        } catch (Exception ignored) { }
    }

    private static synchronized void save() {
        try {
            File parent = FILE.getParentFile();
            if (parent != null && !parent.exists()) parent.mkdirs();
            try (BufferedWriter out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(FILE), StandardCharsets.UTF_8))) {
                out.write("GAMES=" + games); out.newLine();
                for (Map.Entry<String, Stats> e : ITEMS.entrySet()) {
                    out.write(e.getKey().replace("\\t", "%09") + "\\t" + e.getValue().amount + "\\t" + e.getValue().buys);
                    out.newLine();
                }
            }
        } catch (Exception ignored) { }
    }

    public static synchronized void onGameStarted() { load(); games++; save(); }
    public static synchronized void onChat(String formatted) {
        if (formatted == null) return;
        String plain = formatted.replaceAll("§[0-9A-FK-ORa-fk-or]", "");
        Matcher m = PURCHASE.matcher(plain);
        if (!m.find()) return;
        String name = m.group(1).trim();
        int amount;
        try { amount = Integer.parseInt(m.group(2)); } catch (NumberFormatException ex) { return; }
        if (name.length() == 0 || amount <= 0 || amount > 4096) return;
        load();
        Stats stats = ITEMS.get(name);
        if (stats == null) { stats = new Stats(0, 0); ITEMS.put(name, stats); }
        stats.amount += amount; stats.buys++; save();
    }

    public static synchronized void showSummary() {
        load();
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return;
        mc.thePlayer.addChatMessage(new ChatComponentText("§8§m---------------- §cBedwarsBro §8§m----------------"));
        mc.thePlayer.addChatMessage(new ChatComponentText("§fИстория покупок: §a" + games + " §fматчей записано"));
        List<Map.Entry<String, Stats>> sorted = new ArrayList<Map.Entry<String, Stats>>(ITEMS.entrySet());
        Collections.sort(sorted, new Comparator<Map.Entry<String, Stats>>() {
            public int compare(Map.Entry<String, Stats> a, Map.Entry<String, Stats> b) { return Integer.compare(b.getValue().buys, a.getValue().buys); }
        });
        if (sorted.isEmpty()) mc.thePlayer.addChatMessage(new ChatComponentText("§7Пока нет записанных покупок. Подтверждения магазина будут учитываться автоматически."));
        int limit = Math.min(10, sorted.size());
        for (int i = 0; i < limit; i++) {
            Map.Entry<String, Stats> e = sorted.get(i);
            int frequency = games == 0 ? 0 : (int)(e.getValue().buys * 100L / games);
            mc.thePlayer.addChatMessage(new ChatComponentText("§e" + (i + 1) + ". §f" + e.getKey() + " §8— §a" + e.getValue().buys + " §7покупок, §b" + e.getValue().amount + " §7шт., §c" + frequency + "% §7матчей"));
        }
        mc.thePlayer.addChatMessage(new ChatComponentText("§8Данные локальные: bedwarsbro-shop-history.txt"));
    }

    private static final class Stats {
        int amount; int buys;
        Stats(int amount, int buys) { this.amount = amount; this.buys = buys; }
    }
}