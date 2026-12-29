package com.film.ironbark.client;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.util.Identifier;

final class Parts {
    static ModelPart of(float[][] cubes) {
        ModelData data = new ModelData();
        ModelPartBuilder builder = ModelPartBuilder.create();
        for (float[] c : cubes) builder.uv(0, 0).cuboid(c[0], c[1], c[2], c[3], c[4], c[5]);
        data.getRoot().addChild("main", builder, ModelTransform.NONE);
        return TexturedModelData.of(data, 64, 64).createModel();
    }

    static Identifier texture(String name) {
        return new Identifier("ironbark", "textures/entity/" + name + ".png");
    }
}
