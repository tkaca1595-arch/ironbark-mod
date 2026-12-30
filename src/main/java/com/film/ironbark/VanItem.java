package com.film.ironbark;

import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;

public class VanItem extends Item {
    public VanItem(Settings settings) { super(settings); }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        if (!context.getWorld().isClient) {
            BlockPos pos = context.getBlockPos().offset(context.getSide());
            VanEntity van = new VanEntity(IronbarkMod.VAN, context.getWorld());
            van.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                    context.getPlayerYaw(), 0);
            context.getWorld().spawnEntity(van);
            if (context.getPlayer() != null && !context.getPlayer().getAbilities().creativeMode) {
                context.getStack().decrement(1);
            }
        }
        return ActionResult.success(context.getWorld().isClient);
    }
}
