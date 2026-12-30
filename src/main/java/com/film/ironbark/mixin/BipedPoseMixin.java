package com.film.ironbark.mixin;

import com.film.ironbark.ShotgunItem;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.model.ModelPart;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Дробовик тримають двома руками поперек грудей. */
@Mixin(BipedEntityModel.class)
public class BipedPoseMixin {
    @Shadow @Final public ModelPart rightArm;
    @Shadow @Final public ModelPart leftArm;

    @Inject(method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void ironbark$holdShotgun(LivingEntity entity, float a, float b, float c, float d, float e, CallbackInfo ci) {
        if (entity.getMainHandStack().getItem() instanceof ShotgunItem) {
            rightArm.pitch = -0.75f;
            rightArm.yaw = -0.35f;
            rightArm.roll = 0f;
            leftArm.pitch = -0.95f;
            leftArm.yaw = 0.7f;
            leftArm.roll = 0f;
        }
    }
}
