package com.xy.spyglass_astronomy_reforged.mixin;

import com.xy.spyglass_astronomy_reforged.SpyglassAstronomyClient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "clearLevel(Lnet/minecraft/client/gui/screens/Screen;)V", at = @At("RETURN"))
    private void saveSpace(CallbackInfo ci) {
        SpyglassAstronomyClient.saveSpace();
        SpyglassAstronomyClient.ready = false;
    }

    @Inject(method = "setLevel(Lnet/minecraft/client/multiplayer/ClientLevel;)V", at = @At("TAIL"))
    private void loadSpace(ClientLevel world, CallbackInfo ci) {
        SpyglassAstronomyClient.loadSpace(world, true);
    }
}
