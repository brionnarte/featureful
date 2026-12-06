package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.registry.ModAttachments;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HappyGhast.class)
public abstract class HappyGhastMixin extends Animal {
    protected HappyGhastMixin(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    @ModifyReturnValue(method = "getRiddenInput", at = @At("RETURN"))
    private Vec3 modifySpeed(Vec3 original, @Local(argsOnly = true, name = "controller") Player controller) {
        if (controller.isSprinting()) {
            float sprintSpeed = this.getAttachedOrElse(ModAttachments.WATER_BOOST_TICKS, 0) > 0 ? 3.0F : 1.3f;
            return original.scale(sprintSpeed);
        }
        return original;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(CallbackInfo ci) {
        if (this.isInWaterOrRain()) {
            this.setAttached(ModAttachments.WATER_BOOST_TICKS, 200);
        } else if (this.getAttachedOrElse(ModAttachments.WATER_BOOST_TICKS, 0) > 0) {
            this.setAttached(ModAttachments.WATER_BOOST_TICKS, this.getAttachedOrThrow(ModAttachments.WATER_BOOST_TICKS) - 1);
        }
    }
}
