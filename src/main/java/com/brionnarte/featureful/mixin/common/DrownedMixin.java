package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.data.tag.ModItemTags;
import com.brionnarte.featureful.registry.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Drowned.class)
public abstract class DrownedMixin extends Zombie {
    public DrownedMixin(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    @ModifyArg(method = "addBehaviourGoals", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/zombie/Drowned$DrownedTridentAttackGoal;<init>(Lnet/minecraft/world/entity/monster/RangedAttackMob;DIF)V"), index = 2)
    private int changeAttackInterval(int attackInterval) {
        return 70;
    }

    @Redirect(method = "populateDefaultEquipmentSlots", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/zombie/Drowned;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V", ordinal = 0))
    private void changeTrident(Drowned instance, EquipmentSlot equipmentSlot, ItemStack itemStack) {
        instance.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.SUNKEN_TRIDENT));
        instance.setDropChance(EquipmentSlot.MAINHAND, 0.25f);
    }

    @ModifyVariable(method = "performRangedAttack", at = @At("STORE"), name = "trident")
    private ThrownTrident respectHeldTrident(ThrownTrident trident) {
        return new ThrownTrident(this.level(), this, this.getMainHandItem().is(ModItemTags.TRIDENTS) ? this.getMainHandItem() : new ItemStack(ModItems.SUNKEN_TRIDENT));
    }
}
