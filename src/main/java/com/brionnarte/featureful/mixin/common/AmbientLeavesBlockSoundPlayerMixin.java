package com.brionnarte.featureful.mixin.common;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AmbientLeavesBlockSoundPlayer.class)
public class AmbientLeavesBlockSoundPlayerMixin {
    @Inject(method = "noAmbientSound", at = @At("HEAD"), cancellable = true)
    private static void noAmbientSound(CallbackInfoReturnable<AmbientLeavesBlockSoundPlayer> cir) {
        cir.setReturnValue(AmbientLeavesBlockSoundPlayer.of(SoundEvents.POPLAR_LEAVES_AMBIENT, BlockTags.REQUIRED_FOR_POPLAR_LEAF_AMBIENCE));
    }
}
