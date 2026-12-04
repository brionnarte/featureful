package com.brionnarte.featureful.client.model;

import com.brionnarte.featureful.Featureful;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;

public class GliderModel extends Model<Unit> {
    public static final Identifier TEXTURE = Featureful.id("textures/entity/glider/glider.png");
    public static final Identifier DYED_TEXTURE = Featureful.id("textures/entity/glider/glider_dyed.png");
    public static final Identifier DYED_OVERLAY_TEXTURE = Featureful.id("textures/entity/glider/glider_dyed_overlay.png");

    public GliderModel(ModelPart root) {
        super(root, RenderTypes::entityCutout);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create().texOffs(0, 32).addBox(-8.0F, -19.0F, -6.0F, 16.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("right_handle_r1", CubeListBuilder.create().texOffs(0, 16).addBox(-6.0F, 0.0F, -8.0F, 12.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, -9.0F, 0.0F, 0.0F, 0.0F, 0.9163F));
        root.addOrReplaceChild("left_handle_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, 0.0F, -8.0F, 12.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, -9.0F, 0.0F, 0.0F, 0.0F, -0.9163F));
        root.addOrReplaceChild("right_r1", CubeListBuilder.create().texOffs(44, 44).addBox(-10.0F, 0.0F, -6.0F, 10.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -19.0F, 0.0F, 0.0F, 0.0F, -0.6109F));
        root.addOrReplaceChild("left_r1", CubeListBuilder.create().texOffs(0, 44).addBox(0.0F, 0.0F, -6.0F, 10.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -19.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
        return LayerDefinition.create(meshdefinition, 128, 64);
    }
}
