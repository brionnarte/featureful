package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                dyedItem(ModItems.GLIDER, "dyed_armor");
                shaped(RecipeCategory.TRANSPORTATION, ModItems.GLIDER)
                        .pattern("###")
                        .pattern("///")
                        .pattern("& &")
                        .define('#', Items.PHANTOM_MEMBRANE)
                        .define('/', Items.STICK)
                        .define('&', Items.STRING)
                        .unlockedBy(getHasName(Items.PHANTOM_MEMBRANE), has(Items.PHANTOM_MEMBRANE))
                        .save(output);
                shaped(RecipeCategory.COMBAT, Items.TRIDENT)
                        .define('#', Items.PRISMARINE_SHARD)
                        .define('X', ModItems.SUNKEN_TRIDENT)
                        .pattern("###")
                        .pattern("#X#")
                        .pattern("###")
                        .unlockedBy(getHasName(ModItems.SUNKEN_TRIDENT), has(ModItems.SUNKEN_TRIDENT))
                        .save(output);
            }
        };
    }
}
