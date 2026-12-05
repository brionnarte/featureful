package com.brionnarte.featureful.data.id;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static final ResourceKey<Item> GLIDER = create("glider");
    public static final ResourceKey<Item> SUNKEN_TRIDENT = create("sunken_trident");
    public static final ResourceKey<Item> CONCH_SHELL = create("conch_shell");
    public static final ResourceKey<Item> SNIFFER_EGGSHELL = create("sniffer_eggshell");
    public static final ResourceKey<Item> MUSIC_DISC_CREEP = create("music_disc_creep");

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Featureful.id(name));
    }
}
