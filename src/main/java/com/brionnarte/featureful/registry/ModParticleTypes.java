package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModParticleTypes {
    public static final SimpleParticleType LORD_OF_THE_SKIES = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Featureful.id("lord_of_the_skies"), FabricParticleTypes.simple());

    public static void initialize() {
        Featureful.LOGGER.info("Registering Particle Types");
    }
}
