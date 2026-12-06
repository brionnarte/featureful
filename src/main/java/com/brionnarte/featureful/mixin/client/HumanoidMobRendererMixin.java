package com.brionnarte.featureful.mixin.client;

import com.brionnarte.featureful.client.layer.GliderLayer;
import com.brionnarte.featureful.data.tag.ModItemTags;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HumanoidMobRenderer.class)
public class HumanoidMobRendererMixin {
    @Inject(method = "usesSpearPose", at = @At("HEAD"), cancellable = true)
    private static void usesSpearPose(ItemStack item, HumanoidArm arm, LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (item.is(ModItemTags.TRIDENTS)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Mob;Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;F)V", at = @At("TAIL"))
    private void extractRenderState(Mob entity, HumanoidRenderState state, float partialTicks, CallbackInfo ci) {
        GliderLayer.updateGliderData(entity, state);
    }
}
