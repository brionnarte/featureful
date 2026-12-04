package com.brionnarte.featureful.data.bootstrap;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.registry.ModSoundEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.Instruments;

public class ModInstruments {
    public static final ResourceKey<Instrument> POUR_CONCH_SHELL = create("pour_conch_shell");
    public static final ResourceKey<Instrument> ROAR_CONCH_SHELL = create("roar_conch_shell");
    public static final ResourceKey<Instrument> SHINE_CONCH_SHELL = create("shine_conch_shell");

    private static ResourceKey<Instrument> create(String name) {
        return ResourceKey.create(Registries.INSTRUMENT, Featureful.id(name));
    }

    public static void bootstrap(BootstrapContext<Instrument> context) {
        Instruments.register(context, POUR_CONCH_SHELL, ModSoundEvents.CONCH_SHELL_SOUND_VARIANTS.get(0), 7.0f, 256.0f, 0);
        Instruments.register(context, ROAR_CONCH_SHELL, ModSoundEvents.CONCH_SHELL_SOUND_VARIANTS.get(1), 7.0f, 256.0f, 0);
        Instruments.register(context, SHINE_CONCH_SHELL, ModSoundEvents.CONCH_SHELL_SOUND_VARIANTS.get(2), 7.0f, 256.0f, 0);
    }
}
