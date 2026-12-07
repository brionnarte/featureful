package com.brionnarte.featureful.data.tag;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeTags {
    public static final TagKey<EntityType<?>> DROPS_LEATHER_SMALL = bind("drops_leather_small");
    public static final TagKey<EntityType<?>> DROPS_LEATHER_MEDIUM = bind("drops_leather_medium");
    public static final TagKey<EntityType<?>> DROPS_LEATHER_LARGE = bind("drops_leather_large");

    private static TagKey<EntityType<?>> bind(String name) {
        return TagKey.create(Registries.ENTITY_TYPE, Featureful.id(name));
    }
}
