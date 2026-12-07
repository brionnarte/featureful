package com.brionnarte.featureful;

import com.brionnarte.featureful.data.bootstrap.ModInstruments;
import com.brionnarte.featureful.data.bootstrap.ModJukeboxSongs;
import com.brionnarte.featureful.data.provider.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class FeaturefulDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(ModEntityExtraLootProvider::new);
        pack.addProvider(ModAdvancementProvider::new);
        pack.addProvider(ModBiomeTagsProvider::new);
        pack.addProvider(ModDynamicRegistryProvider::new);
        pack.addProvider(ModEntityLootProvider::new);
        pack.addProvider(ModEntityTypeTagsProvider::new);
        pack.addProvider(ModInstrumentTagsProvider::new);
        pack.addProvider(ModItemTagsProvider::new);
        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModRecipeProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.INSTRUMENT, ModInstruments::bootstrap);
        registryBuilder.add(Registries.JUKEBOX_SONG, ModJukeboxSongs::bootstrap);
    }
}
