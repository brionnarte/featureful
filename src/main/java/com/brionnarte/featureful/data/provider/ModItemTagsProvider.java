package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.data.id.ModItemIds;
import com.brionnarte.featureful.data.tag.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModItemTags.DEER_FOOD).add(BlockItemIds.WILDFLOWERS.item()).add(BlockItemIds.PINK_PETALS.item());
        tag(ModItemTags.TRIDENTS).add(ItemIds.TRIDENT).add(ModItemIds.SUNKEN_TRIDENT);
        tag(ItemTags.BREAKS_DECORATED_POTS).add(ModItemIds.SUNKEN_TRIDENT);
        tag(ItemTags.MEAT).add(ModItemIds.VENISON).add(ModItemIds.COOKED_VENISON);
    }
}
