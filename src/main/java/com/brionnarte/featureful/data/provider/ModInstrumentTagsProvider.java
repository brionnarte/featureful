package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.data.bootstrap.ModInstruments;
import com.brionnarte.featureful.data.tag.ModInstrumentTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Instrument;

import java.util.concurrent.CompletableFuture;

public class ModInstrumentTagsProvider extends FabricTagsProvider<Instrument> {
    public ModInstrumentTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.INSTRUMENT, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModInstrumentTags.CONCH_SHELLS)
                .add(ModInstruments.POUR_CONCH_SHELL)
                .add(ModInstruments.ROAR_CONCH_SHELL)
                .add(ModInstruments.SHINE_CONCH_SHELL);
    }
}
