package com.brionnarte.featureful.event;

import com.brionnarte.featureful.data.tag.ModInstrumentTags;
import com.brionnarte.featureful.registry.ModBlocks;
import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;

public class ModCreativeTabModifiers {
    private static void generateInstrumentTypes(FabricCreativeModeTabOutput output, HolderLookup<Instrument> instruments, Item instrumentItem, TagKey<Instrument> instrumentTagKey) {
        instruments.get(instrumentTagKey).ifPresent(tag -> tag.stream().map(instrument -> InstrumentItem.create(instrumentItem, instrument)).forEach(stack -> output.insertBefore(Items.MUSIC_DISC_13, stack)));
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(
                output -> {
                    output.insertAfter(Items.SNIFFER_EGG, ModBlocks.SUSPICIOUS_SNIFFER_EGG);
                }
        );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(
                output -> {
                    output.insertBefore(Items.ELYTRA, ModItems.GLIDER);
                    output.insertAfter(Items.MUSIC_DISC_TEARS, ModItems.MUSIC_DISC_CREEP);
                    output.getContext().holders().lookup(Registries.INSTRUMENT).ifPresent(instruments -> generateInstrumentTypes(output, instruments, ModItems.CONCH_SHELL, ModInstrumentTags.CONCH_SHELLS));
                }
        );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(
                output -> {
                    output.insertBefore(Items.TRIDENT, ModItems.SUNKEN_TRIDENT);
                }
        );

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(
                output -> {
                    output.insertAfter(Items.BLUE_EGG, ModItems.SNIFFER_EGGSHELL);
                }
        );
    }
}
