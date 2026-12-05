package com.brionnarte.featureful.mixin;

import com.brionnarte.featureful.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SnifferEggBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SnifferEggBlock.class)
public abstract class SnifferEggBlockMixin extends Block {
    public SnifferEggBlockMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;destroyBlock(Lnet/minecraft/core/BlockPos;Z)Z"))
    private void tick(BlockState state, ServerLevel level, BlockPos position, RandomSource random, CallbackInfo ci) {
        popResource(level, position, new ItemStack(ModItems.SNIFFER_EGGSHELL, 1 + random.nextInt(2)));
    }
}
