package com.epicrealms.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class ShadowWraithModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;

    public ShadowWraithModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 16)
                .addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(24, 16)
                .addBox(-1.0F, -2.0F, -1.0F, 2, 14, 2),
                PartPose.offsetAndRotation(-5.0F, 16.0F, 0.0F, 0.0F, 0.0F, -0.35F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(24, 16).mirror()
                .addBox(-1.0F, -2.0F, -1.0F, 2, 14, 2),
                PartPose.offsetAndRotation(5.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.35F));
        root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 32)
                .addBox(-2.0F, 0.0F, 0.0F, 4, 10, 2),
                PartPose.offsetAndRotation(0.0F, 26.0F, 2.0F, 0.5F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 32, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float ageInTicks = state.ageScale;
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        this.rightArm.xRot = (float) Math.cos((float) Math.PI * 2.0F * limbSwing * 0.6662F) * 1.2F * limbSwingAmount - 0.35F;
        this.leftArm.xRot = (float) Math.cos((float) Math.PI * 2.0F * limbSwing * 0.6662F + (float) Math.PI) * 1.2F * limbSwingAmount - 0.35F;
        this.body.yRot = (float) Math.sin(ageInTicks * 0.1F) * 0.05F;
    }

    public ModelPart root() {
        return this.root;
    }
}
