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

        PartDefinition deer = partdefinition.addOrReplaceChild("deer", CubeListBuilder.create(), PartPose.offset(0.0F, 14.0F, -1.0F));

        PartDefinition body = deer.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -7.0F, -7.0F, 10.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0217F, 0.7517F));

        body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 27).addBox(3.0F, -12.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 27).mirror().addBox(-6.0F, -12.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 21).addBox(-3.0F, -12.0F, -2.0F, 6.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(20, 21).addBox(-6.0F, -18.0F, 0.0F, 12.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.0F, -9.0F, -5.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, -6.0F));

        deer.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(20, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0217F, -3.7483F));

        deer.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(20, 27).addBox(-1.25F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.75F, 0.0217F, -3.7483F));

        deer.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(20, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0217F, 5.2517F));

        deer.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(20, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 0.0217F, 5.2517F));

        return LayerDefinition.create(meshdefinition, 64, 64).apply(MeshTransformer.scaling(0.6F));
    }
}
