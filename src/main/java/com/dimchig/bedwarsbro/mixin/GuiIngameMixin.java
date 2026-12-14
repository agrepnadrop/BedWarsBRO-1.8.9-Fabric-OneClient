package com.dimchig.bedwarsbro.mixin;

import com.dimchig.bedwarsbro.ClientFeatures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngame.class)
abstract class GuiIngameMixin {
    @Shadow private Minecraft mc;

    @Inject(method = "renderGameOverlay(F)V", at = @At("TAIL"))
    private void bedwarsbro$renderOverlay(float partialTicks, CallbackInfo ci) {
        String woolWarning = ClientFeatures.getWoolWarningText();
        if (woolWarning != null) {
            ScaledResolution resolution = new ScaledResolution(mc);
            int centerX = resolution.getScaledWidth() / 2;
            int centerY = resolution.getScaledHeight() / 2;
            mc.fontRendererObj.drawStringWithShadow(woolWarning,
                    centerX - mc.fontRendererObj.getStringWidth(woolWarning) / 2,
                    centerY - mc.fontRendererObj.FONT_HEIGHT - 5, 0xFFFF5555);
        }
        String[] bedLines = ClientFeatures.getSingleplayerBedScanLines();
        if (bedLines.length > 0) {
            ScaledResolution scanResolution = new ScaledResolution(mc);
            int scanY = scanResolution.getScaledHeight() - bedLines.length * 10 - 8;
            for (String bedLine : bedLines) {
                mc.fontRendererObj.drawStringWithShadow(bedLine, 6, scanY, 0xFF80FF80);
                scanY += 10;
            }
        }
        if (!ClientFeatures.isOverlayVisible()) return;
        int y = 6;
        mc.fontRendererObj.drawStringWithShadow(ClientFeatures.getOverlayText(), 6, y, 0xFFFFFF);
        y += 11;
        String[] lines = new String[] {
            ClientFeatures.getMatchTimerText(),
            ClientFeatures.getSessionTimerText(),
            ClientFeatures.getGeneratorTimersText(),
            ClientFeatures.getCoordinatesText(),
            ClientFeatures.getFpsText(),
            ClientFeatures.getInventoryText(),
            ClientFeatures.getPotionText()
        };
        int[] colors = new int[] {0x80D8FF, 0xB0FFB0, 0xFFD080, 0xFFFFFF, 0xFFFF80, 0x80FFC0, 0xD0B0FF};
        int eventY = y;
        for (String event : ClientFeatures.getEventFeedLines()) {
            mc.fontRendererObj.drawStringWithShadow(event, 6, eventY, 0xFFB080);
            eventY += 10;
        }
        for (int i = 0; i < lines.length; i++) {
            if (lines[i] != null) {
                mc.fontRendererObj.drawStringWithShadow(lines[i], 6, y, colors[i]);
                y += 11;
            }
        }
    }
}
