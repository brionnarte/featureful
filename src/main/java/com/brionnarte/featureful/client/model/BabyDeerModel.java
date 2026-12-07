package com.brionnarte.featureful.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class BabyDeerModel extends DeerModel {
    public BabyDeerModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition deer = partdefinition.addOrReplaceChild("deer", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, -1.0F));

        PartDefinition body = deer.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -5.0F, -6.0F, 6.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 1.0F));

        body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(24, 0).addBox(2.0F, -10.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 0).mirror().addBox(-4.0F, -10.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 17).addBox(-2.0F, -9.0F, -1.0F, 4.0F, 11.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 6).addBox(-2.0F, -11.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.0F, -7.0F, -3.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -6.0F));

        deer.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(14, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 0.0F, -3.0F));

        deer.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(14, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 0.0F, -3.0F));

        deer.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(14, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 0.0F, 5.0F));

        deer.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(14, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 0.0F, 5.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}
