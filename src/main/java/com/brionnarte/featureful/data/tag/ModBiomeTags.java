package com.brionnarte.featureful.data.tag;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class ModBiomeTags {
    public static final TagKey<Biome> SPAWNS_DEER = bind("spawns_deer");
    public static final TagKey<Biome> SPAWNS_RABBITS_ADDITIONALLY = bind("spawns_rabbits_additionally");

    private static TagKey<Biome> bind(String name) {
        return TagKey.create(Registries.BIOME, Featureful.id(name));
    }
}
