package com.dimchig.bedwarsbro;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;

/** Small, local-only command adapter for the recovered /bwbro help aliases. */
public final class ClientCommandRouter {
    private ClientCommandRouter() {}

    public static boolean handle(String message) {
        if (message == null || !message.startsWith("/")) return false;
        String first = message.trim().split("\\s+")[0].toLowerCase(Locale.ROOT);
        if (first.equals("/bwbroshop")) { PurchaseHistoryTracker.showSummary(); return true; }
        if (first.equals("/bwrainbow") || first.equals("/r")) { sendRainbow(message.trim(), first); return true; }
        if (first.equals("/rs")) { setRainbowPalette(message.trim()); return true; }
        if (first.equals("/bwf") || first.equals("/bwmute")) {
            handleNameList(first.equals("/bwf"), message.trim().split("\\s+"));
            return true;
        }
        String[] parts = message.trim().split("\\s+");
        String command = parts[0].toLowerCase(Locale.ROOT);
        if (!command.equals("/bwbro") && !command.equals("/bedwarswbro") && !command.equals("/bro")) return false;
        String sub = parts.length > 1 ? parts[1].toLowerCase(Locale.ROOT) : "help";
        if ("help".equals(sub) || parts.length == 1) {
            line("§8§m--------------------------------");
            line("§cBedwars§fBro §7v2.6 §8| §bOneClient");
            line("§e/bwbro hud §7— включить/выключить HUD");
            line("§e/bwbro settings §7— открыть настройки (F8)");
            line("§e/bwbro session §7— таймер локальной сессии");
            line("§e/bwbro match §7— таймер матча");
            line("§e/bwbro generators §7— таймеры генераторов");
            line("§e/bwbro coords §7— координаты");
            line("§e/bwbro fps §7— счётчик FPS");
            line("§e/bwbro items §7— счётчик ресурсов");
            line("§e/bwbro potions §7— эффекты зелий");
            line("§e/bwbro events §7— лента событий");
            line("§e/bwbro wool §7— предупреждение о малом запасе шерсти");
            line("§e/bwbro godbridge [off] §7— автоугол годбриджа (только синглплеер)");
            line("§e/bwbro bedscan [off] §7— поиск кроватей (только синглплеер)");
            line("§e/bwbro autosprint [off] §7— автоспринт (только синглплеер)");
            line("§e/bwbro maxwool [off] §7— выбор большего стака шерсти (только синглплеер)");
            line("§e/bwbro bedtool [off] §7— автоподбор инструмента для кровати (только синглплеер)");
            line("§e/bwbroshop §7— история покупок");
            line("§e/r текст §7— отправить радужное сообщение");
            line("§e/rs палитра §7— настроить цвета (/rs help)");
            line("§e/bwf add|remove|list [ник] §7— локальный список друзей");
            line("§e/bwmute add|remove|list [ник] §7— список локальных mute-меток");
            line("§7Клавиши: §eO §7— HUD, §eF8 §7— настройки");
            line("§8§m--------------------------------");
            return true;
        }
        if ("hud".equals(sub)) { ClientFeatures.toggleOverlay(); line("§aHUD: " + (ClientFeatures.isOverlayEnabled() ? "включен" : "выключен")); return true; }
        if ("settings".equals(sub)) { Minecraft.getMinecraft().displayGuiScreen(new com.dimchig.bedwarsbro.gui.GuiBedwarsBroSettings()); return true; }
        if ("session".equals(sub)) { ClientFeatures.toggleSessionTimer(); line("§aТаймер сессии: " + state(ClientFeatures.isSessionTimerEnabled())); return true; }
        if ("match".equals(sub)) { ClientFeatures.toggleMatchTimer(); line("§aТаймер матча: " + state(ClientFeatures.isMatchTimerEnabled())); return true; }
        if ("generators".equals(sub)) { ClientFeatures.toggleGeneratorTimers(); line("§aТаймеры генераторов: " + state(ClientFeatures.isGeneratorTimersEnabled())); return true; }
        if ("coords".equals(sub)) { ClientFeatures.toggleCoordinates(); line("§aКоординаты: " + state(ClientFeatures.isCoordinatesEnabled())); return true; }
        if ("fps".equals(sub)) { ClientFeatures.toggleFps(); line("§aFPS: " + state(ClientFeatures.isFpsEnabled())); return true; }
        if ("items".equals(sub)) { ClientFeatures.toggleInventoryCounter(); line("§aСчетчик предметов: " + state(ClientFeatures.isInventoryCounterEnabled())); return true; }
        if ("potions".equals(sub)) { ClientFeatures.togglePotionTracker(); line("§aЭффекты зелий: " + state(ClientFeatures.isPotionTrackerEnabled())); return true; }
        if ("events".equals(sub)) { ClientFeatures.toggleEventFeed(); line("§aЛента событий: " + state(ClientFeatures.isEventFeedEnabled())); return true; }
        if ("wool".equals(sub)) { ClientFeatures.toggleWoolWarning(); line("§aПредупреждение о шерсти: " + state(ClientFeatures.isWoolWarningEnabled())); return true; }
        if ("godbridge".equals(sub)) {
            boolean enabled = parts.length < 3 || !"off".equalsIgnoreCase(parts[2]);
            if (!Minecraft.getMinecraft().isSingleplayer()) {
                line("§cАвтоугол годбриджа доступен только в одиночном мире.");
            } else {
                SingleplayerAssist.setGodbridgeEnabled(enabled);
                line("§aАвтоугол годбриджа: " + state(enabled));
            }
            return true;
        }
        if ("autosprint".equals(sub) || "maxwool".equals(sub) || "bedtool".equals(sub)) {
            boolean enabled = parts.length < 3 || !"off".equalsIgnoreCase(parts[2]);
            if (!Minecraft.getMinecraft().isSingleplayer()) {
                line("§cЭта функция доступна только в одиночном мире.");
            } else {
                if ("autosprint".equals(sub)) SingleplayerConvenience.setAutoSprint(enabled);
                else if ("maxwool".equals(sub)) SingleplayerConvenience.setMaxWool(enabled);
                else SingleplayerConvenience.setBedAutoTool(enabled);
                line("§a" + sub + ": " + state(enabled));
            }
            return true;
        }
        if ("bedscan".equals(sub)) {
            if (!Minecraft.getMinecraft().isSingleplayer()) {
                line("§cСканер кроватей доступен только в одиночном мире.");
            } else {
                boolean enabled = parts.length < 3 || !"off".equalsIgnoreCase(parts[2]);
                SingleplayerAssist.setBedScanEnabled(enabled);
                line("§aСканер кроватей: " + state(enabled));
            }
            return true;
        }
        line("§cНеизвестная команда. Напиши §e/bwbro help");
        return true;
    }



    /** Formats and sends only the text explicitly supplied by the user in this command. */
    private static void sendRainbow(String command, String alias) {
        String text = command.length() > alias.length() ? command.substring(alias.length()).trim() : "";
        if (text.isEmpty()) {
            line("§eИспользование: " + alias + " текст");
            return;
        }
        boolean global = text.startsWith("!");
        if (global) text = text.substring(1).trim();
        if (text.isEmpty()) {
            line("§eДобавь текст после " + alias);
            return;
        }
        String palette = ClientFeatures.getRainbowPalette();
        String style = ClientFeatures.getRainbowStyle();
        if (palette == null || palette.isEmpty()) palette = "c6eabd";
        final String[] colors = new String[palette.length()];
        for (int i = 0; i < palette.length(); i++) colors[i] = "§" + palette.charAt(i) + style;
        StringBuilder formatted = new StringBuilder();
        int color = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (!Character.isWhitespace(ch)) {
                formatted.append(colors[color++ % colors.length]);
            }
            formatted.append(ch);
        }
        String outgoing = (global ? "!" : "") + formatted + "§r";
        if (outgoing.length() > 100) {
            line("§cСообщение слишком длинное для чата (лимит 100 символов с цветовыми кодами).");
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer != null) mc.thePlayer.sendChatMessage(outgoing);
    }


    private static void setRainbowPalette(String command) {
        String[] parts = command.split("\\s+", 2);
        if (parts.length == 1 || "help".equalsIgnoreCase(parts[1])) {
            line("§e/rs c6eabd §7— задать последовательность цветов");
            line("§e/rs add код §7— добавить цвета");
            line("§e/rs remove код §7— убрать цвета");
            line("§e/rs mirror §7— отзеркалить палитру");
            line("§e/rs rainbow §7— стандартная радуга");
            line("§eДопустимые коды: 0-9, a-f; стиль после +: l, m, n, o");
            line("§7Сейчас: §f" + ClientFeatures.getRainbowPalette()
                    + (ClientFeatures.getRainbowStyle().isEmpty() ? "" : "+" + ClientFeatures.getRainbowStyle()));
            return;
        }
        String arg = parts[1].trim().toLowerCase(Locale.ROOT);
        String palette = ClientFeatures.getRainbowPalette();
        String style = ClientFeatures.getRainbowStyle();
        if ("rainbow".equals(arg)) { palette = "c6eabd"; style = ""; }
        else if ("mirror".equals(arg)) { palette = new StringBuilder(palette).reverse().toString(); }
        else if (arg.startsWith("add ")) { palette += arg.substring(4).replace("+", ""); }
        else if (arg.startsWith("remove ")) {
            String remove = arg.substring(7).replace("+", "");
            for (int i = 0; i < remove.length(); i++) palette = palette.replace(String.valueOf(remove.charAt(i)), "");
        } else {
            String[] split = arg.split("\\+", 2);
            palette = split[0];
            style = split.length > 1 ? split[1] : "";
        }
        if (palette.isEmpty() || palette.length() > 16 || !palette.matches("[0-9a-f]+")
                || !style.matches("[lmno]*")) {
            line("§cНекорректная палитра. Используй /rs help");
            return;
        }
        ClientFeatures.setRainbowPalette(palette, style);
        line("§aПалитра сохранена: §f" + palette + (style.isEmpty() ? "" : "+" + style));
    }

    private static void handleNameList(boolean friends, String[] parts) {
        String kind = friends ? "друзей" : "mute-меток";
        if (parts.length == 1 || "list".equalsIgnoreCase(parts[1])) {
            java.util.List<String> names = LocalNameLists.list(friends);
            line("§6BedwarsBro §8» §fСписок " + kind + ": " + (names.isEmpty() ? "§7пуст" : ""));
            for (String name : names) line("§8 • §f" + name);
            return;
        }
        if (parts.length != 3 || (!"add".equalsIgnoreCase(parts[1]) && !"remove".equalsIgnoreCase(parts[1]))) {
            line("§eИспользование: " + (friends ? "/bwf" : "/bwmute") + " add|remove|list [ник]");
            return;
        }
        boolean add = "add".equalsIgnoreCase(parts[1]);
        boolean changed = add ? LocalNameLists.add(friends, parts[2]) : LocalNameLists.remove(friends, parts[2]);
        line(changed ? "§aЗапись " + (add ? "добавлена" : "удалена") + ": §f" + parts[2]
                     : "§eСписок не изменён: §f" + parts[2] + " §7(уже есть или отсутствует)");
    }

    private static String state(boolean enabled) { return enabled ? "включены" : "выключены"; }

    private static void line(String text) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer != null) mc.thePlayer.addChatMessage(new ChatComponentText(text));
    }
}
