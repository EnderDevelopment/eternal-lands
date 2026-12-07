package com.epicrealms.client;

import com.epicrealms.EpicRealms;
import com.epicrealms.entity.ModEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = "epicrealms", dist = Dist.CLIENT)
public final class EpicRealmsClient {
    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.SHADOW_WRAITH, ShadowWraithModel::createLayer);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SHADOW_WRAITH.get(), ShadowWraithRenderer::new);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Nothing extra needed yet; renderers self-register via events above.
    }
}
