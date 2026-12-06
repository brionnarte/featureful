package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.registry.ModMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;

@Mixin(ClearAllStatusEffectsConsumeEffect.class)
public class ClearAllStatusEffectsConsumeEffectMixin {
    @Inject(method = "apply", at = @At("HEAD"), cancellable = true)
    private void apply(Level level, ItemStack stack, LivingEntity user, CallbackInfoReturnable<Boolean> cir) {
        if (user.level().isClientSide()) {
            cir.setReturnValue(false);
        }
        if (user.getActiveEffectsMap().isEmpty()) {
            cir.setReturnValue(false);
        }
        HashMap<Holder<MobEffect>, MobEffectInstance> copy = new HashMap<>(user.getActiveEffectsMap());
        copy.keySet().removeIf(holder -> holder.equals(ModMobEffects.LORD_OF_THE_SKIES));
        user.getActiveEffectsMap().keySet().removeIf(copy::containsKey);
        user.onEffectsRemoved(copy.values());
        cir.setReturnValue(false);
    }
}
