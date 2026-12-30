package com.film.ironbark;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class VanEntity extends Entity {
    private float speed;

    public VanEntity(EntityType<?> type, World world) {
        super(type, world);
        setStepHeight(1.0f);
    }

    @Override
    public void tick() {
        super.tick();
        if (!isLogicalSideForUpdatingMovement()) {
            setVelocity(Vec3d.ZERO);
            return;
        }
        float forward = 0;
        float side = 0;
        LivingEntity driver = getControllingPassenger();
        if (driver != null) {
            forward = driver.forwardSpeed;
            side = driver.sidewaysSpeed;
        }
        if (forward > 0) speed = Math.min(speed + 0.02f, 0.55f);
        else if (forward < 0) speed = Math.max(speed - 0.03f, -0.2f);
        else speed *= 0.92f;

        if (Math.abs(speed) > 0.01f) {
            setYaw(getYaw() - Math.signum(side) * 3.5f * Math.signum(speed) * Math.min(1f, Math.abs(speed) * 4));
        }
        float rad = getYaw() * MathHelper.RADIANS_PER_DEGREE;
        double fall = isOnGround() ? -0.08 : getVelocity().y - 0.08;
        setVelocity(-MathHelper.sin(rad) * speed, fall, MathHelper.cos(rad) * speed);
        move(MovementType.SELF, getVelocity());
        if (horizontalCollision) speed *= 0.5f;
    }

    @Override
    public ActionResult interact(PlayerEntity player, Hand hand) {
        if (player.isSneaking()) return ActionResult.PASS;
        if (!getWorld().isClient) player.startRiding(this);
        return ActionResult.success(getWorld().isClient);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (getWorld().isClient || isRemoved()) return true;
        if (source.getAttacker() instanceof PlayerEntity player && !hasPassengers()) {
            if (!player.getAbilities().creativeMode) dropItem(IronbarkMod.VAN_ITEM);
            discard();
            return true;
        }
        return false;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return getPassengerList().size() < 2;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof LivingEntity living ? living : null;
    }

    @Override
    protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater updater) {
        if (!hasPassenger(passenger)) return;
        double x = getPassengerList().indexOf(passenger) == 0 ? 0.45 : -0.45;
        Vec3d seat = new Vec3d(x, 0, 0.7).rotateY(-getYaw() * MathHelper.RADIANS_PER_DEGREE);
        updater.accept(passenger, getX() + seat.x, getY() + 0.6 + passenger.getHeightOffset(), getZ() + seat.z);
    }

    @Override
    public boolean canHit() { return !isRemoved(); }

    @Override
    public boolean isCollidable() { return true; }

    @Override
    protected void initDataTracker() {}

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {}

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {}
}
