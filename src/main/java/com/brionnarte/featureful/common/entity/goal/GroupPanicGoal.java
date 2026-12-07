package com.brionnarte.featureful.common.entity.goal;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class GroupPanicGoal extends PanicGoal {
    public GroupPanicGoal(PathfinderMob mob, double speedModifier) {
        super(mob, speedModifier);
    }

    @Override
    protected boolean shouldPanic() {
        double within = this.mob.getAttributeValue(Attributes.FOLLOW_RANGE);
        AABB searchAabb = AABB.unitCubeFromLowerCorner(this.mob.position()).inflate(within, 10.0, within);
        List<? extends PathfinderMob> nearby = this.mob.level().getEntitiesOfClass(this.mob.getClass(), searchAabb, EntitySelector.NO_SPECTATORS);
        for (PathfinderMob pathfinderMob : nearby) {
            if (pathfinderMob.getLastDamageSource() != null && pathfinderMob.getLastDamageSource().is(DamageTypeTags.PANIC_CAUSES)) {
                return true;
            }
        }
        return super.shouldPanic();
    }
}
