package com.dimchig.bedwarsbro.gui;

import com.dimchig.bedwarsbro.ClientFeatures;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public final class GuiBedwarsBroSettings extends GuiScreen {
    private GuiButton overlayButton, timerButton, coordinatesButton, fpsButton;

    @Override
    public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2 - 55;
        overlayButton = new GuiButton(1, x, y, 200, 20, overlayLabel());
        timerButton = new GuiButton(3, x, y + 24, 200, 20, timerLabel());
        coordinatesButton = new GuiButton(4, x, y + 48, 200, 20, coordinatesLabel());
        fpsButton = new GuiButton(5, x, y + 72, 200, 20, fpsLabel());
        buttonList.add(overlayButton);
        buttonList.add(timerButton);
        buttonList.add(coordinatesButton);
        buttonList.add(fpsButton);
        buttonList.add(new GuiButton(2, x, y + 102, 200, 20, "Done"));
    }

    private String overlayLabel() { return "Status overlay: " + (ClientFeatures.isOverlayEnabled() ? "ON" : "OFF"); }
    private String timerLabel() { return "Session timer: " + (ClientFeatures.isSessionTimerEnabled() ? "ON" : "OFF"); }
    private String coordinatesLabel() { return "Coordinates: " + (ClientFeatures.isCoordinatesEnabled() ? "ON" : "OFF"); }
    private String fpsLabel() { return "FPS counter: " + (ClientFeatures.isFpsEnabled() ? "ON" : "OFF"); }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (!button.enabled) return;
        switch (button.id) {
            case 1: ClientFeatures.toggleOverlay(); overlayButton.displayString = overlayLabel(); break;
            case 3: ClientFeatures.toggleSessionTimer(); timerButton.displayString = timerLabel(); break;
            case 4: ClientFeatures.toggleCoordinates(); coordinatesButton.displayString = coordinatesLabel(); break;
            case 5: ClientFeatures.toggleFps(); fpsButton.displayString = fpsLabel(); break;
            case 2: mc.displayGuiScreen(null); break;
            default: break;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "BedwarsBro Settings", width / 2, height / 2 - 87, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Minecraft 1.8.9 | OneClient", width / 2, height / 2 - 73, 0xA0A0A0);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
