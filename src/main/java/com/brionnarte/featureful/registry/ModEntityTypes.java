package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.common.entity.Deer;
import com.brionnarte.featureful.data.id.ModEntityTypeIds;
import com.brionnarte.featureful.data.tag.ModBiomeTags;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEntityTypes {
    public static final EntityType<Deer> DEER = register(
            ModEntityTypeIds.DEER,
            EntityType.Builder.of(Deer::new, MobCategory.CREATURE)
                    .sized(0.75f, 1.4f)
                    .eyeHeight(1.3f)
                    .clientTrackingRange(10),
            Deer.createAttributes()
    );

    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    @SuppressWarnings("DataFlowIssue")
    private static <T extends LivingEntity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> builder, AttributeSupplier.Builder attributes) {
        EntityType<T> type = register(key, builder);
        FabricDefaultAttributeRegistry.register(type, attributes);
        return type;
    }

    public static void initialize() {
        Featureful.LOGGER.info("Registering Entity Types");

        FabricDefaultAttributeRegistry.MODIFY.register(context -> {
            context.modify(EntityTypes.RABBIT, (_, builder) -> builder.add(Attributes.SAFE_FALL_DISTANCE, 6.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.5));
        });

        SpawnPlacements.register(ModEntityTypes.DEER, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.tag(ModBiomeTags.SPAWNS_DEER), MobCategory.CREATURE, ModEntityTypes.DEER, 8, 4, 4);
        BiomeModifications.addSpawn(BiomeSelectors.tag(ModBiomeTags.SPAWNS_RABBITS_ADDITIONALLY), MobCategory.CREATURE, EntityTypes.RABBIT, 4, 2, 3);
    }
}
