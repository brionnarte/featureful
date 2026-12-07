package com.brionnarte.featureful.event;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.registry.ModEntityTypes;
import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.advancement.v1.AdvancementEvents;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.triggers.BredAnimalsTrigger;
import net.minecraft.advancements.triggers.ChanneledLightningTrigger;
import net.minecraft.advancements.triggers.ConsumeItemTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;

public class ModAdvancementModifiers {
    public static void initialize() {
        Identifier throwTrident = Identifier.withDefaultNamespace("adventure/throw_trident");
        Identifier veryVeryFrightening = Identifier.withDefaultNamespace("adventure/very_very_frightening");
        Identifier breedAllAnimals = Identifier.withDefaultNamespace("husbandry/bred_all_animals");
        Identifier balancedDiet = Identifier.withDefaultNamespace("husbandry/balanced_diet");

        AdvancementEvents.MODIFY.register((id, builder, _, provider) -> {
            HolderLookup.RegistryLookup<EntityType<?>> entities = provider.lookupOrThrow(Registries.ENTITY_TYPE);
            HolderLookup.RegistryLookup<Item> items = provider.lookupOrThrow(Registries.ITEM);

            if (id.equals(throwTrident)) {
                builder.parent(FabricAdvancementProvider.createPlaceholder(Featureful.id("adventure/get_sunken_trident")));
            }
            if (id.equals(veryVeryFrightening)) {
                builder.removeCriterion("struck_villager");
                builder.addCriterion("struck_creeper", ChanneledLightningTrigger.TriggerInstance.channeledLightning(EntityPredicate.Builder.entity().of(entities, EntityTypes.CREEPER)));
                builder.requireCriterion("struck_creeper");
            }
            if (id.equals(breedAllAnimals)) {
                builder.addCriterion("deer", BredAnimalsTrigger.TriggerInstance.bredAnimals(EntityPredicate.Builder.entity().of(entities, ModEntityTypes.DEER)));
                builder.requireCriterion("deer");
            }
            if (id.equals(balancedDiet)) {
                builder.addCriterion("venison", ConsumeItemTrigger.TriggerInstance.usedItem(items, ModItems.VENISON));
                builder.addCriterion("cooked_venison", ConsumeItemTrigger.TriggerInstance.usedItem(items, ModItems.COOKED_VENISON));
                builder.requireCriterion("venison");
                builder.requireCriterion("cooked_venison");
            }
        });
    }
}
