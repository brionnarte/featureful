package com.brionnarte.featureful.mixin.client;

import net.minecraft.client.model.animal.rabbit.AdultRabbitModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AdultRabbitModel.class)
public class AdultRabbitModelMixin {
    @Inject(method = "createBodyLayer", at = @At("HEAD"), cancellable = true)
    private static void createBodyLayer(CallbackInfoReturnable<LayerDefinition> cir) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 4.0F));
        body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -5.0F, 8.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6068F, -4.0782F, -0.3927F, 0.0F, 0.0F));
        PartDefinition frontlegs = body.addOrReplaceChild("frontlegs", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.8331F, -5.243F, -0.3927F, 0.0F, 0.0F));
        frontlegs.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(36, 18).addBox(-0.9F, -1.0F, -0.9F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 1.9239F, 0.3827F, 0.3927F, 0.0F, 0.0F));
        frontlegs.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(44, 18).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.9239F, 0.4827F, 0.3927F, 0.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.9979F, -5.4776F));
        head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(32, 0).addBox(-1.0F, -4.2929F, -0.1213F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, -3.7071F, -0.8787F));
        head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(26, 0).addBox(-1.0F, -4.2929F, -0.1213F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -3.7071F, -0.8787F));
        body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 16).addBox(-2.0F, -3.0084F, -1.0125F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.6069F, 1.9218F, -0.3927F, 0.0F, 0.0F));
        PartDefinition backLegs = root.addOrReplaceChild("backlegs", CubeListBuilder.create(), PartPose.offset(0.0f, 23.0f, 4.0f));
        PartDefinition rightBackLeg = backLegs.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(), PartPose.offset(-3.0f, 0.5f, 0.0f));
        rightBackLeg.addOrReplaceChild("right_haunch", CubeListBuilder.create().texOffs(20, 24).addBox(-1.0f, 0.0f, -5.0f, 2.0f, 1.0f, 6.0f), PartPose.offsetAndRotation(0.0f, -0.5f, 0.0f, 0.0f, 0.3927f, 0.0f));
        PartDefinition leftBackLeg = backLegs.addOrReplaceChild("left_hind_leg", CubeListBuilder.create(), PartPose.offset(3.0f, 0.5f, 0.0f));
        leftBackLeg.addOrReplaceChild("left_haunch", CubeListBuilder.create().texOffs(36, 24).addBox(-1.0f, 0.0f, -5.0f, 2.0f, 1.0f, 6.0f), PartPose.offsetAndRotation(0.0f, -0.5f, 0.0f, 0.0f, -0.3927f, 0.0f));
        cir.setReturnValue(LayerDefinition.create(mesh, 64, 64));
    }
}
