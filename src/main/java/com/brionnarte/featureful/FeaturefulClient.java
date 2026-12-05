package com.brionnarte.featureful;

import com.brionnarte.featureful.client.ModBuiltinPacks;
import com.brionnarte.featureful.client.ModModelLayers;
import com.brionnarte.featureful.client.ModParticleFactories;
import com.brionnarte.featureful.client.layer.GliderLayer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;

public class FeaturefulClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModBuiltinPacks.registerBuiltinPacks();
        ModModelLayers.registerModelLayers();
        ModParticleFactories.registerFactories();
        LivingEntityRenderLayerRegistrationCallback.EVENT.register((entityType, entityRenderer, registrationHelper, context) -> {
            if (entityRenderer instanceof AvatarRenderer<?> avatarRenderer) {
                registrationHelper.register(new GliderLayer<>(avatarRenderer, context.getModelSet()));
            }
        });
    }
}
