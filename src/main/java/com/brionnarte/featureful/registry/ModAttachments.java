package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.ItemStack;

public class ModAttachments {
    public static final AttachmentType<Integer> WATER_BOOST_TICKS = AttachmentRegistry.create(
            Featureful.id("water_boost_ticks"),
            builder -> builder
                    .initializer(() -> 0)
                    .persistent(Codec.INT)
                    .syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.allButTarget())
    );
    public static final AttachmentType<Integer> GLIDER_GLIDING_TICKS = AttachmentRegistry.create(
            Featureful.id("glider_gliding_ticks"),
            builder -> builder
                    .initializer(() -> 0)
                    .persistent(Codec.INT)
                    .syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.allButTarget())
    );
    public static final AttachmentType<Float> GLIDER_MOMENTUM = AttachmentRegistry.create(
            Featureful.id("glider_momentum"),
            builder -> builder
                    .initializer(() -> 1.0F)
                    .persistent(Codec.FLOAT)
                    .syncWith(ByteBufCodecs.FLOAT, AttachmentSyncPredicate.allButTarget())
    );
    public static final AttachmentType<Boolean> GLIDER_BOOSTING = AttachmentRegistry.create(
            Featureful.id("glider_boosting"),
            builder -> builder
                    .initializer(() -> false)
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.allButTarget())
    );
    public static final AttachmentType<ItemStack> ORIGINAL_STACK = AttachmentRegistry.create(
            Featureful.id("original_stack"),
            builder -> builder
                    .initializer(() -> ItemStack.EMPTY)
                    .persistent(ItemStack.CODEC)
                    .syncWith(ItemStack.STREAM_CODEC, AttachmentSyncPredicate.allButTarget())
    );

    public static void initialize() {
        Featureful.LOGGER.info("Registering Attachments");
    }
}
