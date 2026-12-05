package com.brionnarte.featureful.data.provider;

import com.brionnarte.featureful.registry.ModBlocks;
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

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        createSuspiciousSnifferEgg(generator);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generateGlider(generator);
        generateConchShell(generator);
        generator.generateSpear(ModItems.SUNKEN_TRIDENT);
        generator.generateFlatItem(ModItems.SNIFFER_EGGSHELL, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MUSIC_DISC_CREEP, ModelTemplates.FLAT_ITEM);
    }

    private void createSuspiciousSnifferEgg(BlockModelGenerators generator) {
        generator.registerSimpleFlatItemModel(ModBlocks.SUSPICIOUS_SNIFFER_EGG.asItem());
        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.SUSPICIOUS_SNIFFER_EGG, BlockModelGenerators.plainVariant(ModelTemplates.SNIFFER_EGG.create(ModBlocks.SUSPICIOUS_SNIFFER_EGG, TextureMapping.snifferEgg("_not_cracked"), generator.modelOutput))));
    }

    private void generateConchShell(ItemModelGenerators generator) {
        ItemModel.Unbaked normal = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModItems.CONCH_SHELL));
        ItemModel.Unbaked tooting = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModItems.CONCH_SHELL, "_blowing"));
        generator.generateBooleanDispatch(ModItems.CONCH_SHELL, ItemModelUtils.isUsingItem(), tooting, normal);
    }

    private void generateGlider(ItemModelGenerators generator) {
        Identifier dyedModel = ModelLocationUtils.getModelLocation(ModItems.GLIDER, "_dyed");
        Identifier dyedBrokenModel = ModelLocationUtils.getModelLocation(ModItems.GLIDER, "_dyed_broken");

        Material baseLayer = TextureMapping.getItemTexture(ModItems.GLIDER, "_dyed_overlay");
        Material tintedLayer = TextureMapping.getItemTexture(ModItems.GLIDER, "_dyed");

        Material baseLayerBroken = TextureMapping.getItemTexture(ModItems.GLIDER, "_dyed_broken_overlay");
        Material tintedLayerBroken = TextureMapping.getItemTexture(ModItems.GLIDER, "_dyed_broken");

        ModelTemplates.TWO_LAYERED_ITEM.create(dyedModel, TextureMapping.layered(baseLayer, tintedLayer), generator.modelOutput);
        ModelTemplates.TWO_LAYERED_ITEM.create(dyedBrokenModel, TextureMapping.layered(baseLayerBroken, tintedLayerBroken), generator.modelOutput);

        generator.generateBooleanDispatch(
                ModItems.GLIDER,
                ItemModelUtils.hasComponent(DataComponents.DYED_COLOR),
                ItemModelUtils.conditional(new Broken(),
                        ItemModelUtils.tintedModel(dyedBrokenModel, ItemModelUtils.constantTint(-1), new Dye(0)),
                        ItemModelUtils.tintedModel(dyedModel, ItemModelUtils.constantTint(-1), new Dye(0))
                ),
                ItemModelUtils.conditional(new Broken(),
                        ItemModelUtils.plainModel(generator.createFlatItemModel(ModItems.GLIDER, "_broken", ModelTemplates.FLAT_ITEM)),
                        ItemModelUtils.plainModel(generator.createFlatItemModel(ModItems.GLIDER, ModelTemplates.FLAT_ITEM))
                )
        );
    }
}
