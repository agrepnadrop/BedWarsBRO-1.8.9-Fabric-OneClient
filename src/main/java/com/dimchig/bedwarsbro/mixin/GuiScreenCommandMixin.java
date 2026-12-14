package com.dimchig.bedwarsbro.mixin;

import com.dimchig.bedwarsbro.ClientCommandRouter;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiScreen.class)
abstract class GuiScreenCommandMixin {
    @Inject(method = "sendChatMessage(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
    private void bedwarsbro$handleLocalCommands(String message, boolean addToChat, CallbackInfo ci) {
        if (ClientCommandRouter.handle(message)) ci.cancel();
    }
}
