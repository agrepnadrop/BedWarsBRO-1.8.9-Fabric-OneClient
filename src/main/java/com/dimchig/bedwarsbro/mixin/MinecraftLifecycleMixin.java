package com.dimchig.bedwarsbro.mixin;

import com.dimchig.bedwarsbro.BedWarsBroClient;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
abstract class MinecraftLifecycleMixin {
    @Inject(method = "startGame()V", at = @At("RETURN"))
    private void bedwarsbro$afterStartup(CallbackInfo ci) {
        BedWarsBroClient.onGameReady();
    }

    @Inject(method = "runTick()V", at = @At("TAIL"))
    private void bedwarsbro$clientTick(CallbackInfo ci) {
        BedWarsBroClient.tick();
    }
}
