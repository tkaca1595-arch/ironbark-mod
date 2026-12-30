package com.film.ironbark;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class VanItem extends Item {
    public VanItem(Settings settings) { super(settings); }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        PlayerEntity player = context.getPlayer();
        if (!world.isClient) {
            VanEntity van = new VanEntity(IronbarkMod.VAN, world);
            Vec3d pos = context.getHitPos();
            van.refreshPositionAndAngles(pos.x, pos.y + 0.05, pos.z, player == null ? 0 : player.getYaw(), 0);
            world.spawnEntity(van);
            if (player != null && !player.getAbilities().creativeMode) context.getStack().decrement(1);
        }
        return ActionResult.success(world.isClient);
    }
}
