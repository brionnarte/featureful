package com.brionnarte.featureful.mixin.client;

import com.brionnarte.featureful.client.ModRenderStateData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandLayer.class)
public abstract class ItemInHandLayerMixin {
    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ArmedEntityRenderState;FF)V", at = @At("HEAD"), cancellable = true)
    private void avoidRenderingWhenGliding(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, ArmedEntityRenderState state, float yRot, float xRot, CallbackInfo ci) {
        Boolean data = state.getData(ModRenderStateData.GLIDING);
        if (data != null && data) {
            ci.cancel();
        }
    }

    @Inject(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"))
    private void preRenderItem(ArmedEntityRenderState state, ItemStackRenderState item, ItemStack itemStack, HumanoidArm arm, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, CallbackInfo ci) {
        boolean isRightArmUsingTrident = arm == HumanoidArm.RIGHT && state.rightArmPose == HumanoidModel.ArmPose.THROW_TRIDENT;
        boolean isLeftArmUsingTrident = arm == HumanoidArm.LEFT && state.leftArmPose == HumanoidModel.ArmPose.THROW_TRIDENT;

        if (isRightArmUsingTrident || isLeftArmUsingTrident) {
            poseStack.rotateDegrees(Axis.ZP, 180.0f);
        }
    }
}