package com.brionnarte.featureful.client.layer;

import com.brionnarte.featureful.client.ModModelLayers;
import com.brionnarte.featureful.client.ModRenderStateData;
import com.brionnarte.featureful.client.model.GliderModel;
import com.brionnarte.featureful.common.item.GliderItem;
import com.brionnarte.featureful.registry.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ARGB;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;

public class GliderLayer<S extends LivingEntityRenderState, M extends EntityModel<S>> extends RenderLayer<S, M> {
    private final GliderModel model;

    public GliderLayer(RenderLayerParent<S, M> renderer, EntityModelSet modelSet) {
        super(renderer);
        this.model = new GliderModel(modelSet.bakeLayer(ModModelLayers.GLIDER));
    }

    public static void updateGliderData(LivingEntity entity, LivingEntityRenderState state) {
        if (!GliderItem.isGliding(entity))
            return;

        ItemStack mainHandItem = entity.getMainHandItem();
        ItemStack offhandItem = entity.getOffhandItem();

        boolean gliderInMainHand = mainHandItem.is(ModItems.GLIDER);
        boolean gliderInOffhand = offhandItem.is(ModItems.GLIDER);

        state.setData(ModRenderStateData.GLIDING, gliderInMainHand || gliderInOffhand);
        if (gliderInMainHand && mainHandItem.has(DataComponents.DYED_COLOR)) {
            state.setData(ModRenderStateData.GLIDER_COLOR, mainHandItem.get(DataComponents.DYED_COLOR));
        } else if (gliderInOffhand && offhandItem.has(DataComponents.DYED_COLOR)) {
            state.setData(ModRenderStateData.GLIDER_COLOR, offhandItem.get(DataComponents.DYED_COLOR));
        }
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, S state, float yRot, float xRot) {
        Boolean gliding = state.getData(ModRenderStateData.GLIDING);
        if (gliding == null || !gliding) return;
        poseStack.pushPose();
        poseStack.translate(0.0, -1.25, 0.0);

        DyedItemColor dyedItemColor = state.getData(ModRenderStateData.GLIDER_COLOR);
        if (dyedItemColor == null) {
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, GliderModel.TEXTURE, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        } else {
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entityCutout(GliderModel.DYED_TEXTURE), state.lightCoords, OverlayTexture.NO_OVERLAY, ARGB.opaque(dyedItemColor.rgb()), null, state.outlineColor);
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, GliderModel.DYED_OVERLAY_TEXTURE, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        }
        poseStack.popPose();
    }
}
