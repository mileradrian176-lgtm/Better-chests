package com.betterstarterchest;

import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Loot for the Better and Best chests. */
public final class StarterLoot {
    private StarterLoot() {}

    public static List<ItemStack> roll(StarterTier tier, Random rnd) {
        List<ItemStack> out = new ArrayList<ItemStack>();
        if (tier == StarterTier.BETTER) {
            add(out, rnd, new ItemStack(Items.TOTEM_OF_UNDYING), 1.0);
            add(out, rnd, new ItemStack(Items.FIREWORK_ROCKET, 32), 1.0);
            add(out, rnd, new ItemStack(Items.ELYTRA), 0.3);
            add(out, rnd, new ItemStack(Items.TOTEM_OF_UNDYING), 1.0);
            add(out, rnd, new ItemStack(Items.FIREWORK_ROCKET, 32), 1.0);
            add(out, rnd, new ItemStack(Items.ELYTRA), 0.3);
            add(out, rnd, new ItemStack(Items.IRON_INGOT, 16), 1.0);
            add(out, rnd, new ItemStack(Items.STONE_PICKAXE), 1.0);
            add(out, rnd, new ItemStack(Items.STONE_AXE), 1.0);
            add(out, rnd, new ItemStack(Items.STONE_SHOVEL), 1.0);
            add(out, rnd, new ItemStack(Items.STONE_SWORD), 1.0);
            add(out, rnd, new ItemStack(Blocks.COBBLESTONE, 32), 1.0);
            add(out, rnd, new ItemStack(Items.COAL, 16), 1.0);
            add(out, rnd, new ItemStack(Blocks.TORCH, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.OAK_LOG, 16), 1.0);
            add(out, rnd, new ItemStack(Items.COOKED_BEEF, 12), 1.0);
            add(out, rnd, new ItemStack(Blocks.CRAFTING_TABLE), 1.0);
            add(out, rnd, new ItemStack(Blocks.FURNACE), 1.0);
            add(out, rnd, new ItemStack(Items.BUCKET), 0.5);
            add(out, rnd, new ItemStack(Items.SHIELD), 0.4);
            add(out, rnd, new ItemStack(Items.BOW), 0.3);
            add(out, rnd, new ItemStack(Items.ARROW, 16), 0.3);
        } else if (tier == StarterTier.BEST) {
            add(out, rnd, new ItemStack(Items.TOTEM_OF_UNDYING), 1.0);
            add(out, rnd, new ItemStack(Items.FIREWORK_ROCKET, 64), 1.0);
            add(out, rnd, new ItemStack(Items.ELYTRA), 0.5);
            add(out, rnd, new ItemStack(Items.IRON_INGOT, 32), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_PICKAXE), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_AXE), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_SHOVEL), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_SWORD), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_HELMET), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_CHESTPLATE), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_LEGGINGS), 1.0);
            add(out, rnd, new ItemStack(Items.IRON_BOOTS), 1.0);
            add(out, rnd, new ItemStack(Items.SHIELD), 1.0);
            add(out, rnd, new ItemStack(Items.BUCKET), 1.0);
            add(out, rnd, new ItemStack(Items.BOW), 1.0);
            add(out, rnd, new ItemStack(Items.ARROW, 32), 1.0);
            add(out, rnd, new ItemStack(Items.COOKED_BEEF, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.TORCH, 64), 1.0);
            add(out, rnd, new ItemStack(Blocks.OAK_LOG, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.COBBLESTONE, 64), 1.0);
            add(out, rnd, new ItemStack(Items.COAL, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.CRAFTING_TABLE), 1.0);
            add(out, rnd, new ItemStack(Blocks.FURNACE), 1.0);
            add(out, rnd, new ItemStack(Items.DIAMOND, 3), 0.2);
            add(out, rnd, new ItemStack(Items.DIAMOND_PICKAXE), 0.2);
            add(out, rnd, new ItemStack(Items.DIAMOND_SWORD), 0.2);
            add(out, rnd, new ItemStack(Items.GOLDEN_APPLE, 3), 0.5);
            add(out, rnd, new ItemStack(Items.ENDER_PEARL, 4), 0.3);
        }
        return out;
    }

    private static void add(List<ItemStack> out, Random rnd, ItemStack stack, double chance) {
        if (chance >= 1.0 || rnd.nextDouble() < chance) out.add(stack);
    }
}
