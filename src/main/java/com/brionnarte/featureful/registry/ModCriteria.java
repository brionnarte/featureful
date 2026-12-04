package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.common.advancement.BoostedWithGliderTrigger;
import com.brionnarte.featureful.common.advancement.SpawnedPhantomsTrigger;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModCriteria {
    public static final SpawnedPhantomsTrigger SPAWNED_PHANTOMS = register("spawned_phantoms", new SpawnedPhantomsTrigger());
    public static final BoostedWithGliderTrigger BOOSTED_WITH_GLIDER = register("boosted_with_glider", new BoostedWithGliderTrigger());

    private static <T extends CriterionTrigger<?>> T register(final String name, final T criterion) {
        return Registry.register(BuiltInRegistries.TRIGGER_TYPES, Featureful.id(name), criterion);
    }

    public static void initialize() {
        Featureful.LOGGER.info("Registering Criteria");
    }
}
