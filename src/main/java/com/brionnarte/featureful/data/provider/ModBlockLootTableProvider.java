package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.registry.ModBlocks;
import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        this.add(ModBlocks.SUSPICIOUS_SNIFFER_EGG, block -> this.createSingleItemTableWithSilkTouch(block, ModItems.SNIFFER_EGGSHELL, ContextIntProviders.exactly(2)));
    }
}
