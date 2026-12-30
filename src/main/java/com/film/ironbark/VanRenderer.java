package com.film.ironbark;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class VanRenderer extends EntityRenderer<VanEntity> {
    private static final String[] PARTS = {"white", "black", "grey", "yellow", "red"};
    private final ModelPart model;

    public VanRenderer(EntityRendererFactory.Context context) {
        super(context);
        model = build().createModel();
        shadowRadius = 1.4f;
    }

    private static TexturedModelData build() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("white", ModelPartBuilder.create().cuboid(-16f, 8f, -32f, 32f, 26f, 38f).cuboid(-16f, 8f, 6f, 32f, 12f, 20f).cuboid(-16f, 8f, 26f, 32f, 10f, 6f).cuboid(-16f, 31f, 6f, 32f, 3f, 18f).cuboid(-16f, 20f, 23f, 2f, 11f, 2f).cuboid(14f, 20f, 23f, 2f, 11f, 2f).cuboid(-1f, 20f, 23f, 2f, 11f, 2f), ModelTransform.NONE);
        root.addChild("black", ModelPartBuilder.create().cuboid(-18f, 0f, -26f, 5f, 10f, 11f).cuboid(-18f, 0f, 14f, 5f, 10f, 11f).cuboid(13f, 0f, -26f, 5f, 10f, 11f).cuboid(13f, 0f, 14f, 5f, 10f, 11f), ModelTransform.NONE);
        root.addChild("grey", ModelPartBuilder.create().cuboid(-16f, 7f, 32f, 32f, 4f, 2f).cuboid(-16f, 7f, -34f, 32f, 4f, 2f).cuboid(-6f, 11f, 32f, 12f, 5f, 0.5f).cuboid(-18f, 21f, 22f, 2f, 5f, 2f).cuboid(16f, 21f, 22f, 2f, 5f, 2f), ModelTransform.NONE);
        root.addChild("yellow", ModelPartBuilder.create().cuboid(-14f, 12f, 32f, 5f, 4f, 1f).cuboid(9f, 12f, 32f, 5f, 4f, 1f), ModelTransform.NONE);
        root.addChild("red", ModelPartBuilder.create().cuboid(-15f, 12f, -33f, 3f, 6f, 1f).cuboid(12f, 12f, -33f, 3f, 6f, 1f), ModelTransform.NONE);
        return TexturedModelData.of(data, 256, 256);
    }

    @Override
    public void render(VanEntity van, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider consumers, int light) {
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
        for (String part : PARTS) {
            Identifier texture = new Identifier("ironbark", "textures/entity/van_" + part + ".png");
            model.getChild(part).render(matrices, consumers.getBuffer(RenderLayer.getEntitySolid(texture)),
                    light, OverlayTexture.DEFAULT_UV);
        }
        matrices.pop();
        super.render(van, yaw, tickDelta, matrices, consumers, light);
    }

    @Override
    public Identifier getTexture(VanEntity van) {
        return new Identifier("ironbark", "textures/entity/van_white.png");
    }
}
