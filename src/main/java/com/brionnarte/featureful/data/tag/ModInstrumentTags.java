package com.brionnarte.featureful.data.tag;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Instrument;

public class ModInstrumentTags {
    public static final TagKey<Instrument> CONCH_SHELLS = bind("conch_shells");

    private static TagKey<Instrument> bind(String name) {
        return TagKey.create(Registries.INSTRUMENT, Featureful.id(name));
    }
}
