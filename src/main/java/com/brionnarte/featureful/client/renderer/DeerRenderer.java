package com.brionnarte.featureful.client.renderer;

import com.brionnarte.featureful.Featureful;
import com.brionnarte.featureful.client.ModModelLayers;
import com.brionnarte.featureful.client.model.AdultDeerModel;
import com.brionnarte.featureful.client.model.BabyDeerModel;
import com.brionnarte.featureful.client.model.DeerModel;
import com.brionnarte.featureful.client.state.DeerRenderState;
import com.brionnarte.featureful.common.entity.Deer;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

@SuppressWarnings("deprecation")
public class DeerRenderer extends AgeableMobRenderer<Deer, DeerRenderState, DeerModel> {
    public static final Identifier TEXTURE = Featureful.id("textures/entity/deer/deer.png");
    public static final Identifier BABY_TEXTURE = Featureful.id("textures/entity/deer/deer_baby.png");

    public DeerRenderer(EntityRendererProvider.Context context) {
        super(context, new AdultDeerModel(context.bakeLayer(ModModelLayers.DEER)), new BabyDeerModel(context.bakeLayer(ModModelLayers.DEER_BABY)), 0.6F);
    }

    @Override
    public Identifier getTextureLocation(DeerRenderState state) {
        return state.isBaby ? BABY_TEXTURE : TEXTURE;
    }

    @Override
    public DeerRenderState createRenderState() {
        return new DeerRenderState();
    }

    @Override
    public void extractRenderState(Deer entity, DeerRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.isSprinting = entity.isSprinting();
    }
}
