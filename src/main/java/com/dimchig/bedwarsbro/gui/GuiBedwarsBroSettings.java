package com.dimchig.bedwarsbro.gui;

import com.dimchig.bedwarsbro.ClientFeatures;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public final class GuiBedwarsBroSettings extends GuiScreen {
    private GuiButton[] toggles;
    @Override public void initGui() {
        buttonList.clear();
        int left = width / 2 - 205;
        int right = width / 2 + 5;
        int top = height / 2 - 67;
        toggles = new GuiButton[] {
            new GuiButton(1, left, top, 200, 20, overlayLabel()),
            new GuiButton(3, left, top + 25, 200, 20, sessionLabel()),
            new GuiButton(4, left, top + 50, 200, 20, matchLabel()),
            new GuiButton(5, left, top + 75, 200, 20, generatorLabel()),
            new GuiButton(6, left, top + 100, 200, 20, coordinatesLabel()),
            new GuiButton(7, right, top, 200, 20, fpsLabel()),
            new GuiButton(8, right, top + 25, 200, 20, inventoryLabel()),
            new GuiButton(9, right, top + 50, 200, 20, potionLabel()),
            new GuiButton(10, right, top + 75, 200, 20, eventFeedLabel()),
            new GuiButton(11, right, top + 100, 200, 20, woolWarningLabel())
        };
        for (GuiButton b : toggles) buttonList.add(b);
        buttonList.add(new GuiButton(2, width / 2 - 100, top + 155, 200, 20, "Done"));
    }
    private String overlayLabel() { return "Status overlay: " + on(ClientFeatures.isOverlayEnabled()); }
    private String sessionLabel() { return "Session timer: " + on(ClientFeatures.isSessionTimerEnabled()); }
    private String matchLabel() { return "Match timer: " + on(ClientFeatures.isMatchTimerEnabled()); }
    private String generatorLabel() { return "Generator timers: " + on(ClientFeatures.isGeneratorTimersEnabled()); }
    private String coordinatesLabel() { return "Coordinates: " + on(ClientFeatures.isCoordinatesEnabled()); }
    private String fpsLabel() { return "FPS counter: " + on(ClientFeatures.isFpsEnabled()); }
    private String inventoryLabel() { return "Inventory counter: " + on(ClientFeatures.isInventoryCounterEnabled()); }
    private String potionLabel() { return "Potion tracker: " + on(ClientFeatures.isPotionTrackerEnabled()); }
    private String eventFeedLabel() { return "BedWars event feed: " + on(ClientFeatures.isEventFeedEnabled()); }
    private String woolWarningLabel() { return "Low wool warning: " + on(ClientFeatures.isWoolWarningEnabled()); }
    private String on(boolean value) { return value ? "ON" : "OFF"; }
    @Override protected void actionPerformed(GuiButton button) {
        if (!button.enabled) return;
        switch (button.id) {
            case 1: ClientFeatures.toggleOverlay(); toggles[0].displayString = overlayLabel(); break;
            case 3: ClientFeatures.toggleSessionTimer(); toggles[1].displayString = sessionLabel(); break;
            case 4: ClientFeatures.toggleMatchTimer(); toggles[2].displayString = matchLabel(); break;
            case 5: ClientFeatures.toggleGeneratorTimers(); toggles[3].displayString = generatorLabel(); break;
            case 6: ClientFeatures.toggleCoordinates(); toggles[4].displayString = coordinatesLabel(); break;
            case 7: ClientFeatures.toggleFps(); toggles[5].displayString = fpsLabel(); break;
            case 8: ClientFeatures.toggleInventoryCounter(); toggles[6].displayString = inventoryLabel(); break;
            case 9: ClientFeatures.togglePotionTracker(); toggles[7].displayString = potionLabel(); break;
            case 10: ClientFeatures.toggleEventFeed(); toggles[8].displayString = eventFeedLabel(); break;
            case 11: ClientFeatures.toggleWoolWarning(); toggles[9].displayString = woolWarningLabel(); break;
            case 2: mc.displayGuiScreen(null); break;
            default: break;
        }
    }
    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "BedwarsBro Settings", width / 2, height / 2 - 96, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Minecraft 1.8.9 | OneClient", width / 2, height / 2 - 82, 0xA0A0A0);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}