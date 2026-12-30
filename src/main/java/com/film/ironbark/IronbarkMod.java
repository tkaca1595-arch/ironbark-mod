package com.film.ironbark;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ArmorItem;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.SpawnEggItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class IronbarkMod implements ModInitializer {
    private static final List<Item> ITEMS = new ArrayList<>();
    public static Item SHELL;
    public static Item VAN_ITEM;
    public static final EntityType<VanEntity> VAN = FabricEntityTypeBuilder
            .<VanEntity>create(SpawnGroup.MISC, VanEntity::new)
            .dimensions(EntityDimensions.fixed(2.2f, 2.2f))
            .build();
    public static Item SHOTGUN;
    public static Item TIE;
    public static Item VAN_ITEM;

    public static final EntityType<VanEntity> VAN = Registry.register(Registries.ENTITY_TYPE, id("van"),
            FabricEntityTypeBuilder.<VanEntity>create(SpawnGroup.MISC, VanEntity::new)
                    .dimensions(EntityDimensions.fixed(2.2f, 2.2f)).trackRangeBlocks(96).build());
    public static final EntityType<RangerEntity> RANGER = Registry.register(Registries.ENTITY_TYPE, id("ranger"),
            FabricEntityTypeBuilder.<RangerEntity>create(SpawnGroup.MISC, RangerEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6f, 1.95f)).build());

    private static Identifier id(String name) { return new Identifier("ironbark", name); }

    private static Item item(String name, Item item) {
        Registry.register(Registries.ITEM, id(name), item);
        ITEMS.add(item);
        return item;
    }

    private static void register(String name, Block block) {
        Registry.register(Registries.BLOCK, id(name), block);
        item(name, new BlockItem(block, new Item.Settings()));
    }

    private static AbstractBlock.Settings settings() {
        return AbstractBlock.Settings.create().strength(1.5f).nonOpaque();
    }

    private static void block(String name, double[][] boxes) {
        register(name, new FurnitureBlock(settings(), boxes));
    }

    @Override
    public void onInitialize() {
        block("cot", new double[][]{{1.0,3.0,0.0,15.0,5.0,30.0},{1.5,5.0,0.5,14.5,8.0,29.5},{3.0,8.0,23.0,13.0,10.0,28.0},{1.0,3.0,30.0,15.0,13.0,31.0},{1.0,0.0,0.0,3.0,3.0,2.0},{1.0,0.0,29.0,3.0,3.0,31.0},{13.0,0.0,0.0,15.0,3.0,2.0},{13.0,0.0,29.0,15.0,3.0,31.0}});
        block("table", new double[][]{{0.0,13.0,0.0,16.0,15.0,16.0},{1.0,0.0,1.0,3.0,13.0,3.0},{1.0,0.0,13.0,3.0,13.0,15.0},{13.0,0.0,1.0,15.0,13.0,3.0},{13.0,0.0,13.0,15.0,13.0,15.0}});
        block("chair", new double[][]{{3.0,7.0,3.0,13.0,9.0,13.0},{3.0,9.0,11.0,13.0,19.0,13.0},{3.0,0.0,3.0,5.0,7.0,5.0},{3.0,0.0,11.0,5.0,7.0,13.0},{11.0,0.0,3.0,13.0,7.0,5.0},{11.0,0.0,11.0,13.0,7.0,13.0}});
        block("cabinet", new double[][]{{0.0,0.0,2.0,16.0,16.0,16.0},{1.0,1.0,1.0,7.5,15.0,2.0},{8.5,1.0,1.0,15.0,15.0,2.0},{6.0,7.0,0.0,7.0,10.0,1.0},{9.0,7.0,0.0,10.0,10.0,1.0}});
        block("stove", new double[][]{{1.0,0.0,2.0,15.0,13.0,15.0},{3.0,2.0,1.0,13.0,9.0,2.0},{2.0,13.0,3.0,7.0,14.0,8.0},{9.0,13.0,3.0,14.0,14.0,8.0},{9.0,13.0,9.0,14.0,14.0,14.0},{1.0,13.0,14.5,15.0,17.0,15.5}});
        block("radio", new double[][]{{2.0,0.0,5.0,14.0,7.0,11.0},{3.0,1.0,4.5,8.0,6.0,5.0},{9.0,4.0,4.5,13.0,6.0,5.0},{10.0,1.0,4.0,12.0,3.0,5.0},{12.0,7.0,8.0,12.5,16.0,8.5}});
        register("lamp", new LampBlock(settings().luminance(s -> s.get(LampBlock.LIT) ? 14 : 0), new double[][]{{5.0,0.0,5.0,11.0,2.0,11.0},{7.0,2.0,7.0,9.0,9.0,9.0},{4.0,9.0,4.0,12.0,14.0,12.0},{5.0,14.0,5.0,11.0,15.0,11.0}}));
        Item gun = item("shotgun", new ShotgunItem(new Item.Settings().maxCount(1)));
        SHELL = item("shell", new Item(new Item.Settings()));

        SHOTGUN = gun;
        TIE = item("tie", new TieItem(new Item.Settings().maxCount(1)));
        VAN_ITEM = item("van", new VanItem(new Item.Settings().maxCount(1)));
        item("ranger_spawn_egg", new SpawnEggItem(RANGER, 0x34523C, 0x968058, new Item.Settings()));
        FabricDefaultAttributeRegistry.register(RANGER, MobEntity.createMobAttributes());

        Registry.register(Registries.ITEM_GROUP, id("main"), FabricItemGroup.builder()
                .displayName(Text.translatable("itemGroup.ironbark"))
                .icon(() -> new ItemStack(gun))
                .entries((context, entries) -> ITEMS.forEach(entries::add))
                .build());
    }
}
