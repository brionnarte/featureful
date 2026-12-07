package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.common.item.ConchShellItem;
import com.brionnarte.featureful.common.item.GliderItem;
import com.brionnarte.featureful.common.item.TridentProperties;
import com.brionnarte.featureful.data.bootstrap.ModJukeboxSongs;
import com.brionnarte.featureful.data.id.ModItemIds;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.enchantment.Repairable;

import java.util.Optional;
import java.util.function.Function;

public class ModItems {
    public static final Item VENISON = register(ModItemIds.VENISON, Item::new, new Item.Properties()
            .food(Foods.PORKCHOP));
    public static final Item COOKED_VENISON = register(ModItemIds.COOKED_VENISON, Item::new, new Item.Properties()
            .food(Foods.COOKED_PORKCHOP));
    public static final Item GLIDER = register(ModItemIds.GLIDER, GliderItem::new, new Item.Properties()
            .durability(60)
            .repairable(Items.PHANTOM_MEMBRANE));
    public static final Item SUNKEN_TRIDENT = register(ModItemIds.SUNKEN_TRIDENT, TridentItem::new, new Item.Properties()
            .rarity(Rarity.RARE)
            .durability(200)
            .attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 3.0f, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.13043475151062, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .build())
            .component(ModDataComponents.TRIDENT_PROPERTIES, new TridentProperties((byte) 0, 4.0f))
            .component(DataComponents.PIERCING_WEAPON, new PiercingWeapon(true, false, Optional.of(ModSoundEvents.TRIDENT_ATTACK), Optional.of(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.TRIDENT_HIT))))
            .component(DataComponents.ATTACK_RANGE, new AttackRange(2.0f, 4.5f, 2.0f, 6.5f, 0.125f, 0.5f))
            .component(DataComponents.ATTACK_ANIMATION, new SwingAnimation(SwingAnimationType.STAB, (int) (1.15f * 20.0f)))
            .component(DataComponents.MINIMUM_ATTACK_CHARGE, 1.0f)
            .component(DataComponents.WEAPON, new Weapon(1)));
    public static final Item CONCH_SHELL = register(ModItemIds.CONCH_SHELL, ConchShellItem::new, new Item.Properties()
            .rarity(Rarity.UNCOMMON)
            .stacksTo(1)
            .delayedComponent(DataComponents.INSTRUMENT, context -> new InstrumentComponent(context.getOrThrow(Instruments.PONDER_GOAT_HORN))));
    public static final Item MUSIC_DISC_CREEP = register(ModItemIds.MUSIC_DISC_CREEP, Item::new, new Item.Properties()
            .stacksTo(1)
            .rarity(Rarity.RARE)
            .jukeboxPlayable(ModJukeboxSongs.CREEP));
    public static final Item DEER_SPAWN_EGG = register(ModItemIds.DEER_SPAWN_EGG, SpawnEggItem::new, new Item.Properties()
            .spawnEgg(ModEntityTypes.DEER));

    private static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    @SuppressWarnings("deprecation")
    public static void initialize() {
        Featureful.LOGGER.info("Registering Items");

        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(
                Items.TRIDENT, (builder, _, _) -> {
                    float attackDuration = 1.15f;
                    builder
                            .set(DataComponents.REPAIRABLE, new Repairable(HolderSet.direct(Items.PRISMARINE_SHARD.builtInRegistryHolder())))
                            .set(DataComponents.PIERCING_WEAPON, new PiercingWeapon(true, false, Optional.of(ModSoundEvents.TRIDENT_ATTACK), Optional.of(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.TRIDENT_HIT))))
                            .set(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                                    .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 5.0f, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, (double) (1.0f / attackDuration) - 4.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                                    .build())
                            .set(ModDataComponents.TRIDENT_PROPERTIES, TridentProperties.DEFAULT)
                            .set(DataComponents.ATTACK_RANGE, new AttackRange(2.0f, 4.5f, 2.0f, 6.5f, 0.125f, 0.5f))
                            .set(DataComponents.ATTACK_ANIMATION, new SwingAnimation(SwingAnimationType.STAB, (int) (attackDuration * 20.0f)))
                            .set(DataComponents.MINIMUM_ATTACK_CHARGE, 1.0f);
                }
        ));
    }

}
