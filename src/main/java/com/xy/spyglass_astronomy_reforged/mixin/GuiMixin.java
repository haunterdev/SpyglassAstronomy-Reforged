package com.xy.spyglass_astronomy_reforged.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.xy.spyglass_astronomy_reforged.SpyglassAstronomyClient;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class GuiMixin {
    @Unique
    private static final ResourceLocation CONSTELLATION_SPYGLASS_SCOPE = new ResourceLocation(SpyglassAstronomyClient.MODID, "textures/constellation_spyglass_scope.png");
    @Unique
    private static final ResourceLocation STAR_SPYGLASS_SCOPE = new ResourceLocation(SpyglassAstronomyClient.MODID, "textures/star_spyglass_scope.png");

    // Draws the mode scope over the vanilla scope, before the black borders; i and j are its size, k and l its corner.
    @Inject(method = "renderSpyglassOverlay(Lnet/minecraft/client/gui/GuiGraphics;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;fill(Lnet/minecraft/client/renderer/RenderType;IIIIII)V", ordinal = 0))
    public void renderSpyglassMode(GuiGraphics context, float scale, CallbackInfo ci, @Local(ordinal = 2) int k, @Local(ordinal = 3) int l, @Local(ordinal = 0) int i, @Local(ordinal = 1) int j) {
        if (SpyglassAstronomyClient.editMode != 0) {
            context.blit(SpyglassAstronomyClient.editMode == 1 ? CONSTELLATION_SPYGLASS_SCOPE : STAR_SPYGLASS_SCOPE, k, l, -90, 0.0F, 0.0F, i, j, i, j);
        }
    }
}
