package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.common.item.TridentProperties;
import com.brionnarte.featureful.registry.ModAttachments;
import com.brionnarte.featureful.registry.ModDataComponents;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ThrownTrident.class)
public abstract class ThrownTridentMixin extends AbstractArrow {
    protected ThrownTridentMixin(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    @Shadow
    public abstract ItemStack getWeaponItem();

    @Inject(method = "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;)V", at = @At("TAIL"))
    private void init(Level level, LivingEntity owner, ItemStack tridentItem, CallbackInfo ci) {
        this.setAttached(ModAttachments.ORIGINAL_STACK, tridentItem.copy());
    }

    @Inject(method = "<init>(Lnet/minecraft/world/level/Level;DDDLnet/minecraft/world/item/ItemStack;)V", at = @At("TAIL"))
    private void init(Level level, double x, double y, double z, ItemStack tridentItem, CallbackInfo ci) {
        this.setAttached(ModAttachments.ORIGINAL_STACK, tridentItem.copy());
    }

    @ModifyVariable(method = "onHitEntity", at = @At("STORE"), name = "dmg")
    private float changeDamage(float dmg) {
        return getAttachedOrElse(ModAttachments.ORIGINAL_STACK, this.getWeaponItem()).getOrDefault(ModDataComponents.TRIDENT_PROPERTIES, TridentProperties.DEFAULT).projectileDamage();
    }

    @ModifyReturnValue(method = "getLoyaltyFromItem", at = @At("RETURN"))
    private byte changeLoyalty(byte original, @Local(argsOnly = true, name = "tridentItem") ItemStack tridentItem) {
        TridentProperties tridentProperties = tridentItem.get(ModDataComponents.TRIDENT_PROPERTIES);
        if (tridentProperties != null) {
            return (byte) (original + tridentProperties.baseLoyalty());
        }
        return original;
    }

    @Inject(method = "tryPickup", at = @At("HEAD"), cancellable = true)
    private void returnToProperSlot(Player player, CallbackInfoReturnable<Boolean> cir) {
        if (this.pickup == Pickup.DISALLOWED)
            return;
        if (this.pickup == Pickup.CREATIVE_ONLY && player.hasInfiniteMaterials())
            return;
        ItemStack original = getAttachedOrElse(ModAttachments.ORIGINAL_STACK, this.getWeaponItem());
        if (this.isNoPhysics() && this.ownedBy(player) && original.has(ModDataComponents.RETURN_SLOT)) {
            int returnSlot = original.getOrDefault(ModDataComponents.RETURN_SLOT, -1);
            if (returnSlot == Inventory.SLOT_OFFHAND) {
                if (player.getOffhandItem().isEmpty()) {
                    player.setItemInHand(InteractionHand.OFF_HAND, this.getPickupItem());
                    cir.setReturnValue(true);
                }
            } else if (player.getInventory().getItem(returnSlot).isEmpty()) {
                cir.setReturnValue(player.getInventory().add(returnSlot, this.getPickupItem()));
            }
        }
    }
}
