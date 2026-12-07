package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.data.id.ModLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModEntityExtraLootProvider extends SimpleFabricLootTableSubProvider {
    private final HolderLookup.RegistryLookup<Enchantment> enchantments;
    
    public ModEntityExtraLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture, LootContextParamSets.ENTITY);
        enchantments = registryLookupFuture.join().lookupOrThrow(Registries.ENCHANTMENT);
    }

    private void leatherDrop(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer, ResourceKey<LootTable> lootTable, Holder<ContextIntProvider> count) {
        biConsumer.accept(lootTable, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(Items.LEATHER)
                                .apply(SetItemCountFunction.setCount(count))
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0f, 1.0f))))));
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer) {
        leatherDrop(biConsumer, ModLootTables.DROP_LEATHER_SMALL, ContextIntProviders.between(1, 2));
        leatherDrop(biConsumer, ModLootTables.DROP_LEATHER_MEDIUM, ContextIntProviders.between(2, 3));
        leatherDrop(biConsumer, ModLootTables.DROP_LEATHER_LARGE, ContextIntProviders.exactly(3));
    }
}
