package com.epicrealms.client;

import com.epicrealms.EpicRealms;
import com.epicrealms.entity.ShadowWraith;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class ShadowWraithRenderer extends MobRenderer<ShadowWraith, LivingEntityRenderState, ShadowWraithModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(EpicRealms.MOD_ID, "textures/entity/shadow_wraith.png");

    public ShadowWraithRenderer(EntityRendererProvider.Context context) {
        super(context, new ShadowWraithModel(context.bakeLayer(ModModelLayers.SHADOW_WRAITH)), 0.8F);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }
}
