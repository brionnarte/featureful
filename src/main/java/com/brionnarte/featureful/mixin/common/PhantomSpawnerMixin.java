package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.registry.ModCriteria;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.PhantomSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PhantomSpawner.class)
public class PhantomSpawnerMixin {
    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I", ordinal = 5))
    private void tick(ServerLevel level, boolean spawnEnemies, CallbackInfo ci, @Local(name = "player") ServerPlayer serverPlayer) {
        ModCriteria.SPAWNED_PHANTOMS.trigger(serverPlayer);
    }
}