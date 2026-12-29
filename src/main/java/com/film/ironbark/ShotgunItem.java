package com.film.ironbark;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;

/** Правий клік: постріл. Shift + правий клік: зарядити один набій. */
public class ShotgunItem extends Item {
    private static final int MAX_AMMO = 6;
    private static final int PELLETS = 8;
    private static final double RANGE = 24;

    public ShotgunItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack gun = user.getStackInHand(hand);
        int ammo = gun.getOrCreateNbt().getInt("Ammo");

        if (user.isSneaking()) {
            if (ammo >= MAX_AMMO || (!user.getAbilities().creativeMode && !takeShell(user))) {
                return TypedActionResult.fail(gun);
            }
            if (!world.isClient) {
                gun.getOrCreateNbt().putInt("Ammo", ammo + 1);
                sound(world, user, SoundEvents.ITEM_CROSSBOW_LOADING_END, 1f, 0.8f);
                user.sendMessage(Text.literal((ammo + 1) + " / " + MAX_AMMO), true);
            }
            user.getItemCooldownManager().set(this, 12);
        } else if (ammo <= 0) {
            if (!world.isClient) sound(world, user, SoundEvents.BLOCK_LEVER_CLICK, 1f, 1.6f);
            user.getItemCooldownManager().set(this, 8);
        } else {
            if (world.isClient) {
                user.setPitch(user.getPitch() - 6f); // віддача
            } else {
                gun.getOrCreateNbt().putInt("Ammo", ammo - 1);
                fire((ServerWorld) world, user);
                user.sendMessage(Text.literal((ammo - 1) + " / " + MAX_AMMO), true);
            }
            user.getItemCooldownManager().set(this, 20);
        }
        return TypedActionResult.consume(gun);
    }

    private boolean takeShell(PlayerEntity user) {
        for (int i = 0; i < user.getInventory().size(); i++) {
            ItemStack stack = user.getInventory().getStack(i);
            if (stack.isOf(IronbarkMod.SHELL)) {
                stack.decrement(1);
                return true;
            }
        }
        return false;
    }

    private void fire(ServerWorld world, PlayerEntity user) {
        Vec3d eye = user.getEyePos();
        Vec3d look = user.getRotationVec(1f);
        Map<LivingEntity, Float> damage = new HashMap<>();

        for (int i = 0; i < PELLETS; i++) {
            Vec3d dir = look.add(world.random.nextGaussian() * 0.05,
                    world.random.nextGaussian() * 0.05,
                    world.random.nextGaussian() * 0.05).normalize();
            Vec3d end = eye.add(dir.multiply(RANGE));
            HitResult wall = world.raycast(new RaycastContext(eye, end,
                    RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, user));
            if (wall.getType() != HitResult.Type.MISS) end = wall.getPos();

            EntityHitResult hit = ProjectileUtil.raycast(user, eye, end,
                    user.getBoundingBox().stretch(dir.multiply(RANGE)).expand(1),
                    (Entity e) -> e instanceof LivingEntity && !e.isSpectator(), RANGE * RANGE);
            if (hit != null) damage.merge((LivingEntity) hit.getEntity(), 2.5f, Float::sum);
        }
        damage.forEach((target, amount) -> target.damage(world.getDamageSources().playerAttack(user), amount));

        Vec3d muzzle = eye.add(look.multiply(1.2)).add(0, -0.2, 0);
        world.spawnParticles(ParticleTypes.SMOKE, muzzle.x, muzzle.y, muzzle.z, 12, 0.1, 0.1, 0.1, 0.02);
        world.spawnParticles(ParticleTypes.FLAME, muzzle.x, muzzle.y, muzzle.z, 5, 0.05, 0.05, 0.05, 0.02);
        sound(world, user, SoundEvents.ENTITY_GENERIC_EXPLODE, 1.2f, 1.6f);
    }

    private void sound(World world, PlayerEntity user, SoundEvent event, float volume, float pitch) {
        world.playSound(null, user.getX(), user.getY(), user.getZ(), event, SoundCategory.PLAYERS, volume, pitch);
    }
}
