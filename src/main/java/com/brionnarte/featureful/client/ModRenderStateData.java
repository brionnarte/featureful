package com.brionnarte.featureful.client;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.component.DyedItemColor;

public class ModRenderStateData {
    public static final RenderStateDataKey<ItemStackRenderState> ITEM = RenderStateDataKey.create(() -> "item");
    public static final RenderStateDataKey<DyedItemColor> GLIDER_COLOR = RenderStateDataKey.create(() -> "glider_color");
    public static final RenderStateDataKey<Boolean> GLIDING = RenderStateDataKey.create(() -> "gliding");
    public static final RenderStateDataKey<Boolean> IS_VANILLA_ITEM = RenderStateDataKey.create(() -> "is_vanilla_item");
}
