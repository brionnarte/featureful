package com.brionnarte.featureful.data.id;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class ModLootTables {
    public static final ResourceKey<LootTable> DROP_LEATHER_SMALL = register("drop_leather_small");
    public static final ResourceKey<LootTable> DROP_LEATHER_MEDIUM = register("drop_leather_medium");
    public static final ResourceKey<LootTable> DROP_LEATHER_LARGE = register("drop_leather_large");

    private static ResourceKey<LootTable> register(String location) {
        return ResourceKey.create(Registries.LOOT_TABLE, Featureful.id(location));
    }
}
