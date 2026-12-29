package com.film.ironbark.client;

import com.film.ironbark.IronbarkMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;

public class IronbarkClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(IronbarkMod.VAN, VanRenderer::new);
        EntityRendererRegistry.register(IronbarkMod.RANGER, RangerRenderer::new);

        ModelPart green = Parts.of(new float[][]{{-1.5f,0f,-3f,3f,2f,1f},{-1f,2f,-2.8f,2f,2f,0.8f},{-1.5f,4f,-2.8f,3f,2f,0.8f},{-1.5f,8f,-2.8f,3f,1f,0.8f}});
        ModelPart gold = Parts.of(new float[][]{{-1.5f,6f,-2.8f,3f,2f,0.8f},{-1f,9f,-2.8f,2f,1f,0.8f}});
        ArmorRenderer.register((matrices, consumers, stack, entity, slot, light, model) -> {
            matrices.push();
            model.body.rotate(matrices);
            green.render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(Parts.texture("tie_a"))),
                    light, OverlayTexture.DEFAULT_UV);
            gold.render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(Parts.texture("tie_b"))),
                    light, OverlayTexture.DEFAULT_UV);
            matrices.pop();
        }, IronbarkMod.TIE);
    }
}
