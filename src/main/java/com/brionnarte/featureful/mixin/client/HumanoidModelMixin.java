package com.brionnarte.featureful.mixin.client;

import com.brionnarte.featureful.client.ModRenderStateData;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public class HumanoidModelMixin {
    @Shadow
    @Final
    public ModelPart leftArm;

    @Shadow
    @Final
    public ModelPart rightArm;

    @ModifyArg(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/AnimationUtils;bobModelPart(Lnet/minecraft/client/model/geom/ModelPart;FF)V"), index = 2)
    private float noBobWhenGliding(float ageInTicks, @Local(argsOnly = true, name = "state") HumanoidRenderState state) {
        Boolean data = state.getData(ModRenderStateData.GLIDING);
        if (data != null && data) {
            return 0.0f;
        }
        return ageInTicks;
    }

    @Inject(method = "poseLeftArm", at = @At("HEAD"), cancellable = true)
    private void poseLeftArm(HumanoidRenderState state, CallbackInfo ci) {
        Boolean data = state.getData(ModRenderStateData.GLIDING);
        if (data == null || !data) return;
        this.leftArm.xRot = Mth.PI;
        this.leftArm.yRot = 0.01f;
        this.leftArm.zRot = 0.7f;
        ci.cancel();
    }

    @Inject(method = "poseRightArm", at = @At("HEAD"), cancellable = true)
    private void poseRightArm(HumanoidRenderState state, CallbackInfo ci) {
        Boolean data = state.getData(ModRenderStateData.GLIDING);
        if (data == null || !data) return;
        this.rightArm.xRot = Mth.PI;
        this.rightArm.yRot = -0.01f;
        this.rightArm.zRot = -0.7f;
        ci.cancel();
    }

}
