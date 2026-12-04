package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.common.effect.CustomMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ModMobEffects {
    public static final Holder<MobEffect> LORD_OF_THE_SKIES = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Featureful.id("lord_of_the_skies"), new CustomMobEffect(MobEffectCategory.BENEFICIAL, 9539985, ModParticleTypes.LORD_OF_THE_SKIES));

    public static void initialize() {
        Featureful.LOGGER.info("Registering Mob Effects");
    }
}
