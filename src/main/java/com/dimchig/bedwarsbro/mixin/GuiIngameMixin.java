package com.dimchig.bedwarsbro.mixin;

import com.dimchig.bedwarsbro.ClientFeatures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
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
        if (!ClientFeatures.isOverlayVisible()) return;
        int y = 6;
        mc.fontRendererObj.drawStringWithShadow(ClientFeatures.getOverlayText(), 6, y, 0xFFFFFF);
        y += 11;
        String timer = ClientFeatures.getSessionTimerText();
        if (timer != null) {
            mc.fontRendererObj.drawStringWithShadow(timer, 6, y, 0xB0FFB0);
            y += 11;
        }
        String coordinates = ClientFeatures.getCoordinatesText();
        if (coordinates != null) {
            mc.fontRendererObj.drawStringWithShadow(coordinates, 6, y, 0xFFFFFF);
            y += 11;
        }
        String fps = ClientFeatures.getFpsText();
        if (fps != null) mc.fontRendererObj.drawStringWithShadow(fps, 6, y, 0xFFFF80);
    }
}
