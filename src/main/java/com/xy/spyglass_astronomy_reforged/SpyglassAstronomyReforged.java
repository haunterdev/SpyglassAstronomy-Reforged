package com.xy.spyglass_astronomy_reforged;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

/**
 * Forge entry point. Spyglass Astronomy Reforged is client only: on the client dist it runs the client setup
 * (commands, tick listener), and on a dedicated server it loads and does nothing.
 */
@Mod(SpyglassAstronomyClient.MODID)
public class SpyglassAstronomyReforged {
    public SpyglassAstronomyReforged() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            SpyglassAstronomyClient.onInitializeClient();
        }
    }
}
