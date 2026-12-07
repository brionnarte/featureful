package com.brionnarte.featureful.data.id;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static final ResourceKey<Item> VENISON = create("venison");
    public static final ResourceKey<Item> COOKED_VENISON = create("cooked_venison");
    public static final ResourceKey<Item> GLIDER = create("glider");
    public static final ResourceKey<Item> SUNKEN_TRIDENT = create("sunken_trident");
    public static final ResourceKey<Item> CONCH_SHELL = create("conch_shell");
    public static final ResourceKey<Item> MUSIC_DISC_CREEP = create("music_disc_creep");
    public static final ResourceKey<Item> DEER_SPAWN_EGG = create("deer_spawn_egg");

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Featureful.id(name));
    }
}
