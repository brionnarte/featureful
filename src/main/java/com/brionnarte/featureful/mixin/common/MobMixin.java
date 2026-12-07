package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.data.id.ModLootTables;
import com.brionnarte.featureful.data.tag.ModEntityTypeTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public abstract class MobMixin extends LivingEntity {
    protected MobMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Inject(method = "dropCustomDeathLoot", at = @At("HEAD"))
    private void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean killedByPlayer, CallbackInfo ci) {
        if (this.is(ModEntityTypeTags.DROPS_LEATHER_LARGE)) {
            dropFromLootTable(level, source, killedByPlayer, ModLootTables.DROP_LEATHER_LARGE);
        } else if (this.is(ModEntityTypeTags.DROPS_LEATHER_MEDIUM)) {
            dropFromLootTable(level, source, killedByPlayer, ModLootTables.DROP_LEATHER_MEDIUM);
        } else if (this.is(ModEntityTypeTags.DROPS_LEATHER_SMALL)) {
            dropFromLootTable(level, source, killedByPlayer, ModLootTables.DROP_LEATHER_SMALL);
        }
    }
}
