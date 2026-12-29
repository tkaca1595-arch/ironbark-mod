package com.film.ironbark.client;

import com.film.ironbark.RangerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class RangerRenderer extends BipedEntityRenderer<RangerEntity, BipedEntityModel<RangerEntity>> {
    public RangerRenderer(EntityRendererFactory.Context context) {
        super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.PLAYER)), 0.5f);
    }

    @Override
    public void render(RangerEntity ranger, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider consumers, int light) {
        model.rightArmPose = BipedEntityModel.ArmPose.CROSSBOW_HOLD;
        super.render(ranger, yaw, tickDelta, matrices, consumers, light);
    }

    @Override
    public Identifier getTexture(RangerEntity ranger) {
        return Parts.texture("ranger");
    }
}
