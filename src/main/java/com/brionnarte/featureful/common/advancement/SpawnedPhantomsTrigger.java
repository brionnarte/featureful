package com.brionnarte.featureful.common.advancement;

import com.brionnarte.featureful.registry.ModCriteria;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

public class SpawnedPhantomsTrigger extends SimpleCriterionTrigger<SpawnedPhantomsTrigger.TriggerInstance> {
    @Override
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, _ -> true);
    }

    public record TriggerInstance(Optional<Holder<LootItemCondition>> player) implements SimpleInstance {
        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(i -> i.group(LootItemCondition.CODEC.optionalFieldOf("player").forGetter(SpawnedPhantomsTrigger.TriggerInstance::player)).apply(i, TriggerInstance::new));

        public static Criterion<TriggerInstance> spawnedPhantoms() {
            return ModCriteria.SPAWNED_PHANTOMS.createCriterion(new TriggerInstance(Optional.empty()));
        }
    }
}
