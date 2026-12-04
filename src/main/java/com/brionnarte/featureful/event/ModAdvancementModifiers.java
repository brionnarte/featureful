package com.brionnarte.featureful.event;

import com.brionnarte.featureful.Featureful;
import net.fabricmc.fabric.api.advancement.v1.AdvancementEvents;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.triggers.ChanneledLightningTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityTypes;

public class ModAdvancementModifiers {
    public static void initialize() {
        Identifier throwTrident = Identifier.withDefaultNamespace("adventure/throw_trident");
        Identifier veryVeryFrightening = Identifier.withDefaultNamespace("adventure/very_very_frightening");
        AdvancementEvents.MODIFY.register((id, builder, _, provider) -> {
            if (id.equals(throwTrident)) {
                builder.parent(FabricAdvancementProvider.createPlaceholder(Featureful.id("adventure/get_sunken_trident")));
            }
            if (id.equals(veryVeryFrightening)) {
                builder.removeCriterion("struck_villager");
                builder.addCriterion("struck_creeper", ChanneledLightningTrigger.TriggerInstance.channeledLightning(EntityPredicate.Builder.entity().of(provider.lookupOrThrow(Registries.ENTITY_TYPE), EntityTypes.CREEPER)));
                builder.requireCriterion("struck_creeper");
            }
        });
    }
}
