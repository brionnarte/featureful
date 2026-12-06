package com.brionnarte.featureful.common.entity.goal;

import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.JumpGoal;

public class JumpWhileSprintingGoal extends JumpGoal {
    private final Mob mob;
    private final SoundEvent jumpSound;
    private final int interval;

    public JumpWhileSprintingGoal(Mob mob, SoundEvent jumpSound, int interval) {
        this.mob = mob;
        this.jumpSound = jumpSound;
        this.interval = reducedTickDelay(interval);
    }

    @Override
    public boolean canUse() {
        if (this.mob.getRandom().nextInt(this.interval) != 0) {
            return false;
        }
        return this.mob.isSprinting() && this.mob.onGround();
    }

    @Override
    public void start() {
        Direction direction = this.mob.getMotionDirection();
        this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(direction.getStepX() * 0.6, 0.6, direction.getStepZ() * 0.6));
        this.mob.playSound(jumpSound, 1.0F, 1.0F);
    }
}
