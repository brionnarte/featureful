package com.brionnarte.featureful.client;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.client.model.AdultDeerModel;
import com.brionnarte.featureful.client.model.BabyDeerModel;
import com.brionnarte.featureful.client.model.GliderModel;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class ModModelLayers {
    public static final ModelLayerLocation DEER = createMain("deer");
    public static final ModelLayerLocation DEER_BABY = createMain("deer_baby");
    public static final ModelLayerLocation GLIDER = createMain("glider");

    private static ModelLayerLocation createMain(String name) {
        return new ModelLayerLocation(Featureful.id(name), "main");
    }

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(DEER, AdultDeerModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(DEER_BABY, BabyDeerModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(GLIDER, GliderModel::createLayer);
    }
}
