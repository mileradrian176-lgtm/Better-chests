package com.betterstarterchest;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Loot for the Better and Best chests. Edit the numbers here to change it. */
public final class StarterLoot {
    private StarterLoot() {}

    public static List<ItemStack> roll(StarterTier tier, Random rnd) {
        List<ItemStack> out = new ArrayList<ItemStack>();

        if (tier == StarterTier.BETTER) {
            // 100% items
            add(out, rnd, new ItemStack(Items.iron_ingot, 16), 1.0);
            add(out, rnd, new ItemStack(Items.stone_pickaxe), 1.0);
            add(out, rnd, new ItemStack(Items.stone_axe), 1.0);
            add(out, rnd, new ItemStack(Items.stone_shovel), 1.0);
            add(out, rnd, new ItemStack(Items.stone_sword), 1.0);
            add(out, rnd, new ItemStack(Blocks.cobblestone, 32), 1.0);
            add(out, rnd, new ItemStack(Items.coal, 16), 1.0);
            add(out, rnd, new ItemStack(Blocks.torch, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.log, 16, 0), 1.0); // oak
            add(out, rnd, new ItemStack(Items.cooked_beef, 12), 1.0);
            add(out, rnd, new ItemStack(Blocks.crafting_table), 1.0);
            add(out, rnd, new ItemStack(Blocks.furnace), 1.0);
            // chance items
            add(out, rnd, new ItemStack(Items.bucket), 0.5);
            add(out, rnd, new ItemStack(Items.shield), 0.4);
            add(out, rnd, new ItemStack(Items.bow), 0.3);
            add(out, rnd, new ItemStack(Items.arrow, 16), 0.3);
        } else if (tier == StarterTier.BEST) {
            // 100% iron
            add(out, rnd, new ItemStack(Items.iron_ingot, 32), 1.0);
            add(out, rnd, new ItemStack(Items.iron_pickaxe), 1.0);
            add(out, rnd, new ItemStack(Items.iron_axe), 1.0);
            add(out, rnd, new ItemStack(Items.iron_shovel), 1.0);
            add(out, rnd, new ItemStack(Items.iron_sword), 1.0);
            add(out, rnd, new ItemStack(Items.iron_helmet), 1.0);
            add(out, rnd, new ItemStack(Items.iron_chestplate), 1.0);
            add(out, rnd, new ItemStack(Items.iron_leggings), 1.0);
            add(out, rnd, new ItemStack(Items.iron_boots), 1.0);
            // other 100% stuff
            add(out, rnd, new ItemStack(Items.shield), 1.0);
            add(out, rnd, new ItemStack(Items.bucket), 1.0);
            add(out, rnd, new ItemStack(Items.bow), 1.0);
            add(out, rnd, new ItemStack(Items.arrow, 32), 1.0);
            add(out, rnd, new ItemStack(Items.cooked_beef, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.torch, 64), 1.0);
            add(out, rnd, new ItemStack(Blocks.log, 32, 0), 1.0); // oak
            add(out, rnd, new ItemStack(Blocks.cobblestone, 64), 1.0);
            add(out, rnd, new ItemStack(Items.coal, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.crafting_table), 1.0);
            add(out, rnd, new ItemStack(Blocks.furnace), 1.0);
            // 20% diamond (each rolled separately)
            add(out, rnd, new ItemStack(Items.diamond, 3), 0.2);
            add(out, rnd, new ItemStack(Items.diamond_pickaxe), 0.2);
            add(out, rnd, new ItemStack(Items.diamond_sword), 0.2);
            // chance extras
            add(out, rnd, new ItemStack(Items.golden_apple, 3), 0.5);
            add(out, rnd, new ItemStack(Items.ender_pearl, 4), 0.3);
        }
        return out;
    }

    private static void add(List<ItemStack> out, Random rnd, ItemStack stack, double chance) {
        if (chance >= 1.0 || rnd.nextDouble() < chance) {
            out.add(stack);
        }
    }
}
