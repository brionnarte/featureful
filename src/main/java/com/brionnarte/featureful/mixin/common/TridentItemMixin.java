package com.brionnarte.featureful.mixin.common;

import com.brionnarte.featureful.registry.ModDataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TridentItem.class)
public class TridentItemMixin {
    @Inject(method = "releaseUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;consumeAndReturn(ILnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"))
    private void setTridentData(ItemStack itemStack, Level level, LivingEntity entity, int remainingTime, CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player) entity;
        if (ItemStack.isSameItemSameComponents(player.getOffhandItem(), itemStack)) {
            itemStack.set(ModDataComponents.RETURN_SLOT, Inventory.SLOT_OFFHAND);
        } else {
            itemStack.set(ModDataComponents.RETURN_SLOT, player.getInventory().findSlotMatchingItem(itemStack));
        }
    }
}
