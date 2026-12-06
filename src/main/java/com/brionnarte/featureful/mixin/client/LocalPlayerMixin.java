package com.brionnarte.featureful.mixin.client;

import com.brionnarte.featureful.common.item.GliderItem;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin extends AbstractClientPlayer {
    public LocalPlayerMixin(ClientLevel pClientLevel, GameProfile pGameProfile) {
        super(pClientLevel, pGameProfile);
    }

    @Inject(method = "isHandsBusy", at = @At("HEAD"), cancellable = true)
    private void isHandsBusy(CallbackInfoReturnable<Boolean> cir) {
        if (GliderItem.isGliding(this)) {
            cir.setReturnValue(true);
        }
    }
}