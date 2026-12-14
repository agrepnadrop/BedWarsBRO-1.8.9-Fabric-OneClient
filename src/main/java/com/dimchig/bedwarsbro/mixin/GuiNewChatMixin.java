package com.dimchig.bedwarsbro.mixin;

import com.dimchig.bedwarsbro.BedWarsMatchTracker;
import com.dimchig.bedwarsbro.ClientFeatures;
import com.dimchig.bedwarsbro.PurchaseHistoryTracker;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.IChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiNewChat.class)
abstract class GuiNewChatMixin {
    @Inject(method = "printChatMessage(Lnet/minecraft/util/IChatComponent;)V", at = @At("HEAD"))
    private void bedwarsbro$trackMatchMessages(IChatComponent component, CallbackInfo ci) {
        if (component != null) {
            String message = component.getFormattedText();
            BedWarsMatchTracker.onChat(message);
            PurchaseHistoryTracker.onChat(message);
            if (message.contains("Защити свою кровать и сломай чужие кровати.")) PurchaseHistoryTracker.onGameStarted();
            ClientFeatures.onChatMessage(message);
        }
    }
}
