package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.color.item.Dye;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.Broken;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generateGlider(generator, ModItems.GLIDER);
        generateConchShell(generator, ModItems.CONCH_SHELL);
        generator.generateSpear(ModItems.SUNKEN_TRIDENT);
        generator.generateFlatItem(ModItems.VENISON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COOKED_VENISON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MUSIC_DISC_CREEP, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DEER_SPAWN_EGG, ModelTemplates.FLAT_ITEM);
    }

    private void generateConchShell(ItemModelGenerators generator, Item item) {
        ItemModel.Unbaked normal = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item));
        ItemModel.Unbaked tooting = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_blowing"));
        generator.generateBooleanDispatch(item, ItemModelUtils.isUsingItem(), tooting, normal);
    }

    private void generateGlider(ItemModelGenerators generator, Item item) {
        Identifier dyedModel = ModelLocationUtils.getModelLocation(item, "_dyed");
        Identifier dyedBrokenModel = ModelLocationUtils.getModelLocation(item, "_dyed_broken");

        Material baseLayer = TextureMapping.getItemTexture(item, "_dyed_overlay");
        Material tintedLayer = TextureMapping.getItemTexture(item, "_dyed");

        Material baseLayerBroken = TextureMapping.getItemTexture(item, "_dyed_broken_overlay");
        Material tintedLayerBroken = TextureMapping.getItemTexture(item, "_dyed_broken");

        ModelTemplates.TWO_LAYERED_ITEM.create(dyedModel, TextureMapping.layered(baseLayer, tintedLayer), generator.modelOutput);
        ModelTemplates.TWO_LAYERED_ITEM.create(dyedBrokenModel, TextureMapping.layered(baseLayerBroken, tintedLayerBroken), generator.modelOutput);

        generator.generateBooleanDispatch(
                item,
                ItemModelUtils.hasComponent(DataComponents.DYED_COLOR),
                ItemModelUtils.conditional(new Broken(),
                        ItemModelUtils.tintedModel(dyedBrokenModel, ItemModelUtils.constantTint(-1), new Dye(0)),
                        ItemModelUtils.tintedModel(dyedModel, ItemModelUtils.constantTint(-1), new Dye(0))
                ),
                ItemModelUtils.conditional(new Broken(),
                        ItemModelUtils.plainModel(generator.createFlatItemModel(item, "_broken", ModelTemplates.FLAT_ITEM)),
                        ItemModelUtils.plainModel(generator.createFlatItemModel(item, ModelTemplates.FLAT_ITEM))
                )
        );
    }
}
