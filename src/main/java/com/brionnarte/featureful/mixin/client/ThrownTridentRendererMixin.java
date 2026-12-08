package com.brionnarte.featureful.mixin.client;

import com.brionnarte.featureful.FeaturefulClient;
import com.brionnarte.featureful.client.ModBuiltinPacks;
import com.brionnarte.featureful.client.ModRenderStateData;
import com.brionnarte.featureful.registry.ModAttachments;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ThrownTridentRenderer;
import net.minecraft.client.renderer.entity.state.ThrownTridentRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownTridentRenderer.class)
public class ThrownTridentRendererMixin {
    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ThrownTridentRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
    private void submit(ThrownTridentRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
        ItemStackRenderState item = state.getData(ModRenderStateData.ITEM);
        if (item == null || item.isEmpty()) return;

        Boolean isVanillaItem = state.getData(ModRenderStateData.IS_VANILLA_ITEM);
        if (isVanillaItem == null || !isVanillaItem || FeaturefulClient.isPackLoaded(ModBuiltinPacks.FEATUREFUL_ART)) {
            poseStack.pushPose();
            poseStack.rotateDegrees(Axis.YP, state.yRot - 90.0f);
            poseStack.rotateDegrees(Axis.ZP, state.xRot + 225.0f);
            poseStack.scale(1.7f, 1.7f, 0.85f);
            poseStack.translate(0.2, -0.25, 0.0);
            item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
            poseStack.popPose();
            ci.cancel();
        }
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/projectile/arrow/ThrownTrident;Lnet/minecraft/client/renderer/entity/state/ThrownTridentRenderState;F)V", at = @At("TAIL"))
    private void extractRenderState(ThrownTrident entity, ThrownTridentRenderState state, float partialTicks, CallbackInfo ci) {
        state.setData(ModRenderStateData.ITEM, new ItemStackRenderState());
        state.setData(ModRenderStateData.IS_VANILLA_ITEM, entity.getAttachedOrElse(ModAttachments.ORIGINAL_STACK, new ItemStack(Items.TRIDENT)).is(Items.TRIDENT));
        Minecraft.getInstance().getItemModelResolver().updateForNonLiving(state.getDataOrDefault(ModRenderStateData.ITEM, new ItemStackRenderState()), entity.getAttachedOrElse(ModAttachments.ORIGINAL_STACK, new ItemStack(Items.TRIDENT)), ItemDisplayContext.NONE, entity);
    }
}
