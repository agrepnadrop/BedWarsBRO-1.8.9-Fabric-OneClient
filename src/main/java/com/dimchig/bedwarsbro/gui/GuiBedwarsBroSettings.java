package com.dimchig.bedwarsbro.gui;

import com.dimchig.bedwarsbro.ClientFeatures;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public final class GuiBedwarsBroSettings extends GuiScreen {
    private GuiButton overlayButton, sessionButton, matchButton, generatorButton, coordinatesButton, fpsButton, inventoryButton, potionButton, eventFeedButton;

    @Override
    public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2 - 110;
        overlayButton = new GuiButton(1, x, y, 200, 20, overlayLabel());
        sessionButton = new GuiButton(3, x, y + 23, 200, 20, sessionLabel());
        matchButton = new GuiButton(4, x, y + 46, 200, 20, matchLabel());
        generatorButton = new GuiButton(5, x, y + 69, 200, 20, generatorLabel());
        coordinatesButton = new GuiButton(6, x, y + 92, 200, 20, coordinatesLabel());
        fpsButton = new GuiButton(7, x, y + 115, 200, 20, fpsLabel());
        inventoryButton = new GuiButton(8, x, y + 138, 200, 20, inventoryLabel());
        potionButton = new GuiButton(9, x, y + 161, 200, 20, potionLabel());
        eventFeedButton = new GuiButton(10, x, y + 184, 200, 20, eventFeedLabel());
        buttonList.add(overlayButton);
        buttonList.add(sessionButton);
        buttonList.add(matchButton);
        buttonList.add(generatorButton);
        buttonList.add(coordinatesButton);
        buttonList.add(fpsButton);
        buttonList.add(inventoryButton);
        buttonList.add(potionButton);
        buttonList.add(eventFeedButton);
        buttonList.add(new GuiButton(2, x, y + 207, 200, 20, "Done"));
    }

    private String overlayLabel() { return "Status overlay: " + (ClientFeatures.isOverlayEnabled() ? "ON" : "OFF"); }
    private String sessionLabel() { return "Session timer: " + (ClientFeatures.isSessionTimerEnabled() ? "ON" : "OFF"); }
    private String matchLabel() { return "Match timer: " + (ClientFeatures.isMatchTimerEnabled() ? "ON" : "OFF"); }
    private String generatorLabel() { return "Generator timers: " + (ClientFeatures.isGeneratorTimersEnabled() ? "ON" : "OFF"); }
    private String coordinatesLabel() { return "Coordinates: " + (ClientFeatures.isCoordinatesEnabled() ? "ON" : "OFF"); }
    private String fpsLabel() { return "FPS counter: " + (ClientFeatures.isFpsEnabled() ? "ON" : "OFF"); }
    private String inventoryLabel() { return "Inventory counter: " + (ClientFeatures.isInventoryCounterEnabled() ? "ON" : "OFF"); }
    private String potionLabel() { return "Potion tracker: " + (ClientFeatures.isPotionTrackerEnabled() ? "ON" : "OFF"); }
    private String eventFeedLabel() { return "BedWars event feed: " + (ClientFeatures.isEventFeedEnabled() ? "ON" : "OFF"); }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (!button.enabled) return;
        switch (button.id) {
            case 1: ClientFeatures.toggleOverlay(); overlayButton.displayString = overlayLabel(); break;
            case 3: ClientFeatures.toggleSessionTimer(); sessionButton.displayString = sessionLabel(); break;
            case 4: ClientFeatures.toggleMatchTimer(); matchButton.displayString = matchLabel(); break;
            case 5: ClientFeatures.toggleGeneratorTimers(); generatorButton.displayString = generatorLabel(); break;
            case 6: ClientFeatures.toggleCoordinates(); coordinatesButton.displayString = coordinatesLabel(); break;
            case 7: ClientFeatures.toggleFps(); fpsButton.displayString = fpsLabel(); break;
            case 8: ClientFeatures.toggleInventoryCounter(); inventoryButton.displayString = inventoryLabel(); break;
            case 9: ClientFeatures.togglePotionTracker(); potionButton.displayString = potionLabel(); break;
            case 10: ClientFeatures.toggleEventFeed(); eventFeedButton.displayString = eventFeedLabel(); break;
            case 2: mc.displayGuiScreen(null); break;
            default: break;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "BedwarsBro Settings", width / 2, height / 2 - 130, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Minecraft 1.8.9 | OneClient", width / 2, height / 2 - 116, 0xA0A0A0);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
