package com.brionnarte.featureful.event;

import com.brionnarte.featureful.data.tag.ModInstrumentTags;
import com.brionnarte.featureful.registry.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.advancements.predicates.DataComponentMatchers;
import net.minecraft.advancements.predicates.EnchantmentPredicate;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.advancements.predicates.entity.EntityEquipmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityFlagsPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.core.component.predicates.EnchantmentsPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetInstrumentFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.List;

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


        LootTableEvents.MODIFY.register((key, tableBuilder, source, holder) -> {
            if (key.equals(entityTable(EntityTypes.GOAT)) && source.isBuiltin()) {
                HolderLookup.RegistryLookup<Enchantment> enchantments = holder.lookupOrThrow(Registries.ENCHANTMENT);
                tableBuilder.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(Items.MUTTON).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))).apply(SmeltItemFunction.smelted().when(shouldSmeltLoot(enchantments))).apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0f, 1.0f)))));
            }
        });

        LootTableEvents.MODIFY_DROPS.register((holder, context, drops) -> {
            if (holder.is(entityTable(EntityTypes.CREEPER))) {
                Entity entity = context.getOptional(LootContextParams.THIS_ENTITY);
                if (entity instanceof Creeper && ((Creeper) entity).isPowered()) {
                    if (drops.removeIf(stack -> stack.is(ItemTags.CREEPER_DROP_MUSIC_DISCS))) {
                        drops.add(new ItemStack(ModItems.MUSIC_DISC_CREEP));
                    }
                }
            }
        });
    }

    private static ResourceKey<LootTable> entityTable(EntityType<?> entityType) {
        return entityType.getDefaultLootTable().orElseThrow();
    }

    private static AnyOfCondition.Builder shouldSmeltLoot(HolderLookup.RegistryLookup<Enchantment> enchantments) {
        return AnyOfCondition.anyOf(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(true))), LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.DIRECT_ATTACKER, EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().withComponents(DataComponentMatchers.Builder.components().partial(DataComponentPredicates.ENCHANTMENTS, EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(enchantments.getOrThrow(EnchantmentTags.SMELTS_LOOT), MinMaxBounds.Ints.ANY)))).build())))));
    }
}
