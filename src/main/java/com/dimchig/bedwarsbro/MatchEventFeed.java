package com.dimchig.bedwarsbro;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Small local feed built only from messages already visible in normal server chat. */
public final class MatchEventFeed {
    private static final long LIFETIME_MS = 9000L;
    private static final int MAX_LINES = 4;
    private static final List<Entry> EVENTS = new ArrayList<Entry>();
    private MatchEventFeed() {}

    public static void onChat(String formatted) {
        if (formatted == null || formatted.length() == 0) return;
        String plain = formatted.replaceAll("§[0-9A-FK-ORa-fk-or]", "").trim();
        String lower = plain.toLowerCase(java.util.Locale.ROOT);
        String label = null;
        if (lower.contains("ловушка сработала") || lower.contains("trap triggered")) label = "Ловушка активирована";
        else if (lower.contains("разрушил кровать") || lower.contains("bed was destroyed") || lower.contains("bed destroyed")) label = "Кровать разрушена: " + plain;
        else if (lower.contains("команда") && lower.contains("уничтожена")) label = "Команда выбыла: " + plain;
        else if (lower.contains("прокачал улучшение") || lower.contains("upgrade") && lower.contains("level")) label = "Улучшение: " + plain;
        else if (lower.contains("до старта осталось") || lower.contains("game starts in")) label = plain;
        else if (lower.contains("перезагрузка сервера через") || lower.contains("server restart in")) label = plain;
        if (label == null) return;
        synchronized (EVENTS) {
            EVENTS.add(0, new Entry(label, System.currentTimeMillis()));
            while (EVENTS.size() > MAX_LINES) EVENTS.remove(EVENTS.size() - 1);
        }
    }

    public static void tick() {
        long now = System.currentTimeMillis();
        synchronized (EVENTS) {
            Iterator<Entry> it = EVENTS.iterator();
            while (it.hasNext()) if (now - it.next().time > LIFETIME_MS) it.remove();
        }
    }

    public static String[] getLines() {
        synchronized (EVENTS) {
            String[] lines = new String[EVENTS.size()];
            for (int i = 0; i < EVENTS.size(); i++) {
                String value = EVENTS.get(i).text;
                lines[i] = value.length() > 64 ? value.substring(0, 61) + "..." : value;
            }
            return lines;
        }
    }

    private static final class Entry {
        final String text; final long time;
        Entry(String text, long time) { this.text = text; this.time = time; }
    }
}