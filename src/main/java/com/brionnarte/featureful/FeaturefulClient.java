package com.brionnarte.featureful;

import com.brionnarte.featureful.client.ModBuiltinPacks;
import com.brionnarte.featureful.client.ModModelLayers;
import com.brionnarte.featureful.client.layer.GliderLayer;
import com.brionnarte.featureful.client.renderer.DeerRenderer;
import com.brionnarte.featureful.registry.ModEntityTypes;
import com.brionnarte.featureful.registry.ModParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;

public class FeaturefulClient implements ClientModInitializer {
    public static boolean isPackLoaded(Identifier pack) {
        return Minecraft.getInstance().getResourcePackRepository().getSelectedIds().contains(pack.toString());
    }

    @Override
    public void onInitializeClient() {
        ModBuiltinPacks.registerBuiltinPacks();
        ModModelLayers.registerModelLayers();
        EntityRenderers.register(ModEntityTypes.DEER, DeerRenderer::new);
        LivingEntityRenderLayerRegistrationCallback.EVENT.register((_, entityRenderer, registrationHelper, context) -> {
            if (entityRenderer instanceof AvatarRenderer<?> avatarRenderer) {
                registrationHelper.register(new GliderLayer<>(avatarRenderer, context.getModelSet()));
            }
        });
        ParticleProviderRegistry.getInstance().register(ModParticleTypes.LORD_OF_THE_SKIES, SpellParticle.Provider::new);
    }
}
