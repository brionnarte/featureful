package com.brionnarte.featureful.data.tag;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> DEER_FOOD = bind("deer_food");
    public static final TagKey<Item> TRIDENTS = bind("tridents");

    private static TagKey<Item> bind(String name) {
        return TagKey.create(Registries.ITEM, Featureful.id(name));
    }
}
