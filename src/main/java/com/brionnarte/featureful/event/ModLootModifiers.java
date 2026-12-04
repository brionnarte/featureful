package com.brionnarte.featureful.event;

import com.brionnarte.featureful.data.tag.ModInstrumentTags;
import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetInstrumentFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class ModLootModifiers {
    public static void initialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, holder) -> {
            if (key.equals(BuiltInLootTables.BURIED_TREASURE) && source.isBuiltin()) {
                tableBuilder.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(ModItems.CONCH_SHELL).apply(SetInstrumentFunction.setInstrumentOptions(holder.lookupOrThrow(Registries.INSTRUMENT).getOrThrow(ModInstrumentTags.CONCH_SHELLS)))));
            }
        });

        LootTableEvents.MODIFY.register((key, tableBuilder, source, holder) -> {
            if (key.equals(BuiltInLootTables.FISHING_TREASURE) && source.isBuiltin()) {
                tableBuilder.modifyPools(builder -> builder.add(LootItem.lootTableItem(ModItems.CONCH_SHELL).apply(SetInstrumentFunction.setInstrumentOptions(holder.lookupOrThrow(Registries.INSTRUMENT).getOrThrow(ModInstrumentTags.CONCH_SHELLS)))));
            }
        });

        LootTableEvents.MODIFY_DROPS.register((holder, context, drops) -> {
            if (holder.is(EntityTypes.CREEPER.getDefaultLootTable().orElseThrow())) {
                Entity entity = context.getOptional(LootContextParams.THIS_ENTITY);
                if (entity instanceof Creeper && ((Creeper) entity).isPowered()) {
                    if (drops.removeIf(stack -> stack.is(ItemTags.CREEPER_DROP_MUSIC_DISCS))) {
                        drops.add(new ItemStack(ModItems.MUSIC_DISC_CREEP));
                    }
                }
            }
        });
    }
}
