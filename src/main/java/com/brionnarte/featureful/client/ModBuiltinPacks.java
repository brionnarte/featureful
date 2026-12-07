package com.brionnarte.featureful.client;

import com.brionnarte.featureful.Featureful;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ModBuiltinPacks {
    public static final Identifier MUSIC_DISCS = Featureful.id("music_discs");
    public static final Identifier TRIDENT = Featureful.id("trident");
    public static final Identifier LEATHER = Featureful.id("leather");

    public static void registerBuiltinPacks() {
        ModContainer container = FabricLoader.getInstance().getModContainer(Featureful.MOD_ID).orElseThrow();
        ResourceLoader.registerBuiltinPack(MUSIC_DISCS, container, Component.translatable("resourcePack.featureful.music_discs.name"), PackActivationType.DEFAULT_ENABLED);
        ResourceLoader.registerBuiltinPack(TRIDENT, container, Component.translatable("resourcePack.featureful.trident.name"), PackActivationType.DEFAULT_ENABLED);
        ResourceLoader.registerBuiltinPack(LEATHER, container, Component.translatable("resourcePack.featureful.leather.name"), PackActivationType.DEFAULT_ENABLED);
    }
}
