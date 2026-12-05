package com.brionnarte.featureful.client;

import com.brionnarte.featureful.registry.ModParticleTypes;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.SpellParticle;

public class ModParticleFactories {
    public static void registerFactories() {
        ParticleProviderRegistry.getInstance().register(ModParticleTypes.LORD_OF_THE_SKIES, SpellParticle.Provider::new);
    }
}
