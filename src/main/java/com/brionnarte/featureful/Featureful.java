package com.brionnarte.featureful;

import com.brionnarte.featureful.event.ModAdvancementModifiers;
import com.brionnarte.featureful.event.ModCreativeTabModifiers;
import com.brionnarte.featureful.event.ModLootModifiers;
import com.brionnarte.featureful.registry.*;
import net.fabricmc.api.ModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Featureful implements ModInitializer {
    public static final String MOD_ID = "featureful";
    public static final Logger LOGGER = LoggerFactory.getLogger("Featureful");

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static boolean isPackLoaded(String packName) {
        return Minecraft.getInstance().getResourcePackRepository().getSelectedIds().contains(id(packName).toString());
    }

    @Override
    public void onInitialize() {
        ModDataComponents.initialize();
        ModBlocks.initialize();
        ModItems.initialize();
        ModParticleTypes.initialize();
        ModMobEffects.initialize();
        ModSoundEvents.initialize();
        ModAttachments.initialize();
        ModCriteria.initialize();

        ModAdvancementModifiers.initialize();
        ModLootModifiers.initialize();
        ModCreativeTabModifiers.initialize();
    }
}
