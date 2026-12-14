package com.dimchig.bedwarsbro;

import java.util.Collection;
import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;

/** Detects BedWars match state using the same team-name/suffix heuristic as the recovered Forge client. */
public final class BedWarsMatchTracker {
    private static final String[] TEAM_IDS = {
        "_red", "_yellow", "_green", "_aqua", "_blue", "_light_purple", "_gray", "_white"
    };
    private static final String[] TEAM_LABELS = {
        "Красные", "Желтые", "Зеленые", "Голубые", "Синие", "Розовые", "Серые", "Белые"
    };
    private static boolean active;
    private static long startedAt;
    private static long lastCheck;
    private static long chatStartGraceUntil;

    private BedWarsMatchTracker() {}

    public static void tick() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld == null || mc.thePlayer == null) {
            active = false;
            startedAt = 0L;
            chatStartGraceUntil = 0L;
            lastCheck = 0L;
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastCheck < 500L) return;
        lastCheck = now;
        boolean detected = hasBedWarsTeams(mc.theWorld.getScoreboard());
        boolean inGrace = active && now < chatStartGraceUntil;
        boolean nextActive = detected || inGrace;
        if (nextActive && !active) startedAt = now;
        if (!nextActive) startedAt = 0L;
        active = nextActive;
    }

    /** Called from the chat hook for the original server's explicit game-start/end messages. */
    public static void onChat(String formattedText) {
        if (formattedText == null) return;
        String plain = formattedText.replaceAll("§.", "").trim();
        if (plain.contains("Защити свою кровать и сломай чужие кровати.")) {
            if (!active) startedAt = System.currentTimeMillis();
            active = true;
            chatStartGraceUntil = System.currentTimeMillis() + 5000L;
        } else if (plain.contains("Победила команда -")) {
            active = false;
            startedAt = 0L;
        }
    }

    private static boolean hasBedWarsTeams(Scoreboard scoreboard) {
        if (scoreboard == null) return false;
        Collection<ScorePlayerTeam> teams = scoreboard.getTeams();
        int idMatches = 0;
        int labelMatches = 0;
        for (ScorePlayerTeam team : teams) {
            if (team == null || team.getRegisteredName() == null || team.getColorSuffix() == null) continue;
            for (String id : TEAM_IDS) if (team.getRegisteredName().contains(id)) idMatches++;
            for (String label : TEAM_LABELS) if (team.getColorSuffix().contains(label)) labelMatches++;
        }
        return idMatches >= 4 && labelMatches >= 4;
    }

    public static boolean isActive() { return active; }

    public static String getElapsedText() {
        if (!active || startedAt <= 0L) return null;
        long seconds = Math.max(0L, (System.currentTimeMillis() - startedAt) / 1000L);
        return String.format("Match %d:%02d", seconds / 60L, seconds % 60L);
    }
}
