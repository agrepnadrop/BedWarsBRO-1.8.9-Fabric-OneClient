package com.dimchig.bedwarsbro.gui;

import com.dimchig.bedwarsbro.ClientFeatures;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public final class GuiBedwarsBroSettings extends GuiScreen {
    private GuiButton overlayButton;
    private GuiButton timerButton;

    @Override
    public void initGui() {
        buttonList.clear();
        overlayButton = new GuiButton(1, width / 2 - 100, height / 2 - 28, 200, 20, overlayLabel());
        timerButton = new GuiButton(3, width / 2 - 100, height / 2 - 2, 200, 20, timerLabel());
        buttonList.add(overlayButton);
        buttonList.add(timerButton);
        buttonList.add(new GuiButton(2, width / 2 - 100, height / 2 + 26, 200, 20, "Done"));
    }

    private String overlayLabel() {
        return "Status overlay: " + (ClientFeatures.isOverlayEnabled() ? "ON" : "OFF");
    }

    private String timerLabel() {
        return "Session timer: " + (ClientFeatures.isSessionTimerEnabled() ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (!button.enabled) return;
        if (button.id == 1) {
            ClientFeatures.toggleOverlay();
            overlayButton.displayString = overlayLabel();
        } else if (button.id == 3) {
            ClientFeatures.toggleSessionTimer();
            timerButton.displayString = timerLabel();
        } else if (button.id == 2) {
            mc.displayGuiScreen(null);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "BedwarsBro Settings", width / 2, height / 2 - 66, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Minecraft 1.8.9 | OneClient", width / 2, height / 2 - 50, 0xA0A0A0);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
