package com.brionnarte.featureful.client;

import com.brionnarte.featureful.Featureful;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ModBuiltinPacks {
    public static final Identifier FEATUREFUL_ART = Featureful.id("featureful_art");

    public static void registerBuiltinPacks() {
        ModContainer container = FabricLoader.getInstance().getModContainer(Featureful.MOD_ID).orElseThrow();
        ResourceLoader.registerBuiltinPack(FEATUREFUL_ART, container, Component.translatable("resourcePack.featureful_art.name"), PackActivationType.DEFAULT_ENABLED);
    }
}
