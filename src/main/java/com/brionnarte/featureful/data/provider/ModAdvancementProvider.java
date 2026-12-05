package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.common.advancement.BoostedWithGliderTrigger;
import com.brionnarte.featureful.common.advancement.SpawnedPhantomsTrigger;
import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder getSunkenTrident = Advancement.Builder.advancement()
                .parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/kill_a_mob")))
                .display(ModItems.SUNKEN_TRIDENT, Component.translatable("advancement.featureful.get_sunken_trident.title"), Component.translatable("advancement.featureful.get_sunken_trident.description"), AdvancementType.TASK, true, true, false)
                .addCriterion("has_sunken_trident", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SUNKEN_TRIDENT))
                .save(consumer, Featureful.id("adventure/get_sunken_trident"));
        AdvancementHolder spawnPhantoms = Advancement.Builder.advancement()
                .parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/sleep_in_bed")))
                .display(Items.BED.red(), Component.translatable("advancement.featureful.spawn_phantoms.title"), Component.translatable("advancement.featureful.spawn_phantoms.description"), AdvancementType.TASK, true, true, false)
                .addCriterion("spawned_phantoms", SpawnedPhantomsTrigger.TriggerInstance.spawnedPhantoms())
                .save(consumer, Featureful.id("adventure/spawn_phantoms"));
        AdvancementHolder glideOverCampfire = Advancement.Builder.advancement()
                .parent(spawnPhantoms)
                .display(ModItems.GLIDER, Component.translatable("advancement.featureful.glide_over_campfire.title"), Component.translatable("advancement.featureful.glide_over_campfire.description"), AdvancementType.TASK, true, true, false)
                .addCriterion("boosted_with_glider", BoostedWithGliderTrigger.TriggerInstance.boostedWithGlider())
                .save(consumer, Featureful.id("adventure/glide_over_campfire"));
    }
}
