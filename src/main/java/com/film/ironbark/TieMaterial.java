package com.film.ironbark;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class TieMaterial implements ArmorMaterial {
    @Override public int getDurability(ArmorItem.Type type) { return 200; }
    @Override public int getProtection(ArmorItem.Type type) { return 0; }
    @Override public int getEnchantability() { return 1; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ITEM_ARMOR_EQUIP_LEATHER; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.empty(); }
    @Override public String getName() { return "ironbark_tie"; }
    @Override public float getToughness() { return 0; }
    @Override public float getKnockbackResistance() { return 0; }
}
