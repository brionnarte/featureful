package com.brionnarte.featureful.client;

import com.brionnarte.featureful.Featureful;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

public class ModBuiltinPacks {
    public static void registerBuiltinPacks() {
        ResourceLoader.registerBuiltinPack(Featureful.id("music_discs"), FabricLoader.getInstance().getModContainer(Featureful.MOD_ID).orElseThrow(), Component.translatable("resourcePack.featureful.music_discs.name"), PackActivationType.DEFAULT_ENABLED);
        ResourceLoader.registerBuiltinPack(Featureful.id("trident"), FabricLoader.getInstance().getModContainer(Featureful.MOD_ID).orElseThrow(), Component.translatable("resourcePack.featureful.trident.name"), PackActivationType.DEFAULT_ENABLED);
    }
}
