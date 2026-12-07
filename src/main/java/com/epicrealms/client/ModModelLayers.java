package com.epicrealms.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public final class ModModelLayers {
    public static final ModelLayerLocation SHADOW_WRAITH =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("epicrealms", "shadow_wraith"), "main");

    private ModModelLayers() {}
}
