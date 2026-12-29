package com.film.ironbark.client;

import com.film.ironbark.VanEntity;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class VanRenderer extends EntityRenderer<VanEntity> {
    private static final String[] NAMES = {"van_white", "van_black", "van_grey", "van_light", "van_red"};
    private final ModelPart[] parts = {
            Parts.of(new float[][]{{-16f,6f,-32f,32f,30f,28f},{-16f,6f,-4f,32f,3f,30f},{-16f,9f,-4f,2f,10f,30f},{14f,9f,-4f,2f,10f,30f},{-16f,19f,-4f,2f,15f,3f},{14f,19f,-4f,2f,15f,3f},{-16f,19f,23f,2f,15f,3f},{14f,19f,23f,2f,15f,3f},{-16f,34f,-4f,32f,2f,30f},{-14f,9f,24f,28f,11f,2f},{-15f,6f,26f,30f,11f,8f}}),
            Parts.of(new float[][]{{-18f,0f,-26f,4f,11f,11f},{-18f,0f,17f,4f,11f,11f},{14f,0f,-26f,4f,11f,11f},{14f,0f,17f,4f,11f,11f},{-16f,6f,34f,32f,4f,2f},{-16f,6f,-34f,32f,4f,2f},{-7f,11f,34f,14f,4f,1f},{-8f,20f,20f,6f,1f,4f}}),
            Parts.of(new float[][]{{-19f,3f,-23f,1f,5f,5f},{-19f,3f,20f,1f,5f,5f},{18f,3f,-23f,1f,5f,5f},{18f,3f,20f,1f,5f,5f},{-12f,36f,-28f,1f,2f,48f},{11f,36f,-28f,1f,2f,48f},{-12f,37f,-20f,24f,1f,1f},{-12f,37f,10f,24f,1f,1f},{-18f,22f,22f,2f,4f,2f},{16f,22f,22f,2f,4f,2f},{-0.5f,9f,-32.5f,1f,24f,1f}}),
            Parts.of(new float[][]{{-13f,12f,34f,5f,4f,1f},{8f,12f,34f,5f,4f,1f}}),
            Parts.of(new float[][]{{-15f,12f,-33f,3f,7f,1f},{12f,12f,-33f,3f,7f,1f}})
    };

    public VanRenderer(EntityRendererFactory.Context context) {
        super(context);
        shadowRadius = 1.4f;
    }

    @Override
    public void render(VanEntity van, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider consumers, int light) {
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
        for (int i = 0; i < parts.length; i++) {
            parts[i].render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(Parts.texture(NAMES[i]))),
                    light, OverlayTexture.DEFAULT_UV);
        }
        matrices.pop();
        super.render(van, yaw, tickDelta, matrices, consumers, light);
    }

    @Override
    public Identifier getTexture(VanEntity van) {
        return Parts.texture("van_white");
    }
}
