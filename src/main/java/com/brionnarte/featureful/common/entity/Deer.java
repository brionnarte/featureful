package com.brionnarte.featureful.common.entity;

import com.brionnarte.featureful.common.entity.goal.GroupPanicGoal;
import com.brionnarte.featureful.common.entity.goal.JumpWhileSprintingGoal;
import com.brionnarte.featureful.data.tag.ModItemTags;
import com.brionnarte.featureful.registry.ModEntityTypes;
import com.brionnarte.featureful.registry.ModSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class Deer extends Animal {
    private static final EntityDimensions BABY_DIMENSIONS = EntityDimensions.scalable(0.5f, 1.0f).withEyeHeight(0.9f);

    public Deer(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 8.0)
                .add(Attributes.MOVEMENT_SPEED, 0.22)
                .add(Attributes.TEMPT_RANGE, 16.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new JumpWhileSprintingGoal(this, this.getLeapingSound(), 24));
        this.goalSelector.addGoal(2, new GroupPanicGoal(this, 2.0));
        this.goalSelector.addGoal(3, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.1, this::isFood, true));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Player.class, 8.0f, 2.0, 2.0));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, AbstractIllager.class, 8.0f, 2.0, 2.0));
        this.goalSelector.addGoal(6, new FollowParentGoal(this, 1.25));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6.0f));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }

    @Override
    public float getAgeScale() {
        return this.isBaby() ? 0.7f : 1.0f;
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return this.isBaby() ? BABY_DIMENSIONS : super.getDefaultDimensions(pose);
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float damageModifier, DamageSource damageSource) {
        if (fallDistance > 1.0) {
            this.playSound(getStepSound(), 1.0f, 1.0f);
        }
        return super.causeFallDamage(fallDistance, damageModifier, damageSource);
    }

    @Override
    public void customServerAiStep(ServerLevel level) {
        if (this.getMoveControl().hasWanted()) {
            double speed = this.getMoveControl().getSpeedModifier();
            this.setSprinting(speed >= 2.0);
        } else {
            this.setSprinting(false);
        }
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return this.isBaby() ? ModSoundEvents.BABY_DEER_AMBIENT : ModSoundEvents.DEER_AMBIENT;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return this.isBaby() ? ModSoundEvents.BABY_DEER_HURT : ModSoundEvents.DEER_HURT;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return this.isBaby() ? ModSoundEvents.BABY_DEER_DEATH : ModSoundEvents.DEER_DEATH;
    }

    @Override
    protected void playEatingSound() {
        this.makeSound(this.isBaby() ? ModSoundEvents.BABY_DEER_EAT : ModSoundEvents.DEER_EAT);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockState) {
        SoundEvent sound = getStepSound();
        this.playSound(sound, 0.15f, 1.0f);
    }

    private SoundEvent getStepSound() {
        return this.isBaby() ? ModSoundEvents.BABY_DEER_STEP : ModSoundEvents.DEER_STEP;
    }

    public @Nullable SoundEvent getLeapingSound() {
        return this.isBaby() ? ModSoundEvents.BABY_DEER_LEAP : ModSoundEvents.DEER_LEAP;
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(ModItemTags.DEER_FOOD);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return ModEntityTypes.DEER.create(level, EntitySpawnReason.BREEDING);
    }
}
