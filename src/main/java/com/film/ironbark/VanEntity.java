package com.film.ironbark;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Фургон: правий клік - сісти, Shift + удар - забрати. */
public class VanEntity extends PathAwareEntity {
    public VanEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        setStepHeight(1.0f);
        setPersistent();
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (player.isSneaking() || getPassengerList().size() >= 2) return ActionResult.PASS;
        if (!getWorld().isClient) player.startRiding(this);
        return ActionResult.success(getWorld().isClient);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (source.isOf(DamageTypes.OUT_OF_WORLD) || source.isOf(DamageTypes.GENERIC_KILL)) {
            return super.damage(source, amount);
        }
        if (!getWorld().isClient && source.getAttacker() instanceof PlayerEntity player && player.isSneaking()) {
            if (!player.getAbilities().creativeMode) dropStack(new ItemStack(IronbarkMod.VAN_ITEM));
            discard();
        }
        return false;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return getPassengerList().size() < 2;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof PlayerEntity player ? player : null;
    }

    @Override
    protected void tickControlled(PlayerEntity driver, Vec3d input) {
        super.tickControlled(driver, input);
        float turn = driver.sidewaysSpeed * 4f;
        if (driver.forwardSpeed < 0) turn = -turn;
        setYaw(getYaw() - turn);
        prevYaw = bodyYaw = headYaw = getYaw();
    }

    @Override
    protected Vec3d getControlledMovementInput(PlayerEntity driver, Vec3d input) {
        float forward = driver.forwardSpeed;
        return new Vec3d(0, 0, forward > 0 ? forward : forward * 0.4f);
    }

    @Override
    protected float getSaddledSpeed(PlayerEntity driver) {
        return 0.3f;
    }

    @Override
    protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater updater) {
        if (!hasPassenger(passenger)) return;
        double side = getPassengerList().indexOf(passenger) == 0 ? 0.45 : -0.45;
        Vec3d offset = new Vec3d(side, 0, 1.1).rotateY((float) -Math.toRadians(getYaw()));
        updater.accept(passenger, getX() + offset.x, getY() + 0.7 + passenger.getHeightOffset(), getZ() + offset.z);
    }

    @Override
    public boolean isPushable() { return false; }

    @Override
    public boolean cannotDespawn() { return true; }
}
