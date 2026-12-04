package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.common.item.TridentProperties;
import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.function.UnaryOperator;

public class ModDataComponents {
    public static final DataComponentType<TridentProperties> TRIDENT_PROPERTIES = register("trident_properties", builder -> builder.persistent(TridentProperties.CODEC).networkSynchronized(TridentProperties.STREAM_CODEC));
    public static final DataComponentType<Integer> RETURN_SLOT = register("return_slot", builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));

    private static <T> DataComponentType<T> register(String name, UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Featureful.id(name), builder.apply(DataComponentType.builder()).build());
    }

    public static void initialize() {
        Featureful.LOGGER.info("Registering Data Components");
    }
}
