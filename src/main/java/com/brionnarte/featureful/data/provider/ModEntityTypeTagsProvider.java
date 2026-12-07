package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.data.id.ModEntityTypeIds;
import com.brionnarte.featureful.data.tag.ModEntityTypeTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.EntityTypeIds;

import java.util.concurrent.CompletableFuture;

public class ModEntityTypeTagsProvider extends FabricTagsProvider.EntityTypeTagsProvider {
    public ModEntityTypeTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModEntityTypeTags.DROPS_LEATHER_LARGE).add(EntityTypeIds.HOGLIN);
        tag(ModEntityTypeTags.DROPS_LEATHER_MEDIUM).add(EntityTypeIds.COW).add(EntityTypeIds.MOOSHROOM);
        tag(ModEntityTypeTags.DROPS_LEATHER_SMALL).add(EntityTypeIds.RABBIT).add(ModEntityTypeIds.DEER);
    }
}
