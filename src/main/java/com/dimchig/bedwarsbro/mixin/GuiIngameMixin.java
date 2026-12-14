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
        if (!ClientFeatures.isOverlayVisible()) return;
        ScaledResolution resolution = new ScaledResolution(mc);
        mc.fontRendererObj.drawStringWithShadow(ClientFeatures.getOverlayText(),
                6, 6, 0xFFFFFF);
    }
}
