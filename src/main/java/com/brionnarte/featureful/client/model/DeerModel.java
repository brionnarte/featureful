package com.brionnarte.featureful.client.model;

import com.brionnarte.featureful.client.animation.DeerAnimation;
import com.brionnarte.featureful.client.state.DeerRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.util.Mth;

public class DeerModel extends EntityModel<DeerRenderState> {
    private final ModelPart head;
    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation runAnimation;

    public DeerModel(ModelPart root) {
        super(root);
        ModelPart deer = root.getChild("deer");
        ModelPart body = deer.getChild(PartNames.BODY);
        this.head = body.getChild(PartNames.HEAD);
        this.walkAnimation = DeerAnimation.WALK.bake(root);
        this.runAnimation = DeerAnimation.RUN.bake(root);
    }

    @Override
    public void setupAnim(DeerRenderState state) {
        super.setupAnim(state);
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        if (state.isSprinting) {
            this.runAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, state.isBaby ? 1.0F : 2.0f, 1.5f);
        } else {
            this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, state.isBaby ? 1.5F : 2.5f, 3.0f);
        }
    }
}
