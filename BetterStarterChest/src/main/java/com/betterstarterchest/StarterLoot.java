package com.betterstarterchest;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class StarterLoot {
    private StarterLoot() {}

    public static List<ItemStack> roll(StarterTier tier, Random rnd) {
        List<ItemStack> out = new ArrayList<ItemStack>();
        if (tier == StarterTier.BETTER) {
            add(out, rnd, new ItemStack(Items.iron_ingot, 16), 1.0);
            add(out, rnd, new ItemStack(Items.stone_pickaxe), 1.0);
            add(out, rnd, new ItemStack(Items.stone_axe), 1.0);
            add(out, rnd, new ItemStack(Items.stone_shovel), 1.0);
            add(out, rnd, new ItemStack(Items.stone_sword), 1.0);
            add(out, rnd, new ItemStack(Blocks.cobblestone, 32), 1.0);
            add(out, rnd, new ItemStack(Items.coal, 16), 1.0);
            add(out, rnd, new ItemStack(Blocks.torch, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.log, 16, 0), 1.0);
            add(out, rnd, new ItemStack(Items.cooked_beef, 12), 1.0);
            add(out, rnd, new ItemStack(Blocks.crafting_table), 1.0);
            add(out, rnd, new ItemStack(Blocks.furnace), 1.0);
            add(out, rnd, new ItemStack(Items.bucket), 0.5);
            add(out, rnd, shield(), 0.4);
            add(out, rnd, new ItemStack(Items.bow), 0.3);
            add(out, rnd, new ItemStack(Items.arrow, 16), 0.3);
        } else if (tier == StarterTier.BEST) {
            add(out, rnd, new ItemStack(Items.iron_ingot, 32), 1.0);
            boolean dPick = rnd.nextDouble() < 0.2;
            boolean dSword = rnd.nextDouble() < 0.2;
            add(out, rnd, new ItemStack(dPick ? Items.diamond_pickaxe : Items.iron_pickaxe), 1.0);
            add(out, rnd, new ItemStack(Items.iron_axe), 1.0);
            add(out, rnd, new ItemStack(Items.iron_shovel), 1.0);
            add(out, rnd, new ItemStack(dSword ? Items.diamond_sword : Items.iron_sword), 1.0);
            add(out, rnd, new ItemStack(Items.iron_helmet), 1.0);
            add(out, rnd, new ItemStack(Items.iron_chestplate), 1.0);
            add(out, rnd, new ItemStack(Items.iron_leggings), 1.0);
            add(out, rnd, new ItemStack(Items.iron_boots), 1.0);
            add(out, rnd, shield(), 1.0);
            add(out, rnd, new ItemStack(Items.bucket), 1.0);
            add(out, rnd, new ItemStack(Items.bow), 1.0);
            add(out, rnd, new ItemStack(Items.arrow, 32), 1.0);
            add(out, rnd, new ItemStack(Items.cooked_beef, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.torch, 64), 1.0);
            add(out, rnd, new ItemStack(Blocks.log, 32, 0), 1.0);
            add(out, rnd, new ItemStack(Blocks.cobblestone, 64), 1.0);
            add(out, rnd, new ItemStack(Items.coal, 32), 1.0);
            add(out, rnd, new ItemStack(Blocks.crafting_table), 1.0);
            add(out, rnd, new ItemStack(Blocks.furnace), 1.0);
            add(out, rnd, new ItemStack(Items.diamond, 3), 0.2);
            add(out, rnd, new ItemStack(Items.golden_apple, 3), 0.5);
            add(out, rnd, new ItemStack(Items.ender_pearl, 4), 0.3);
        }
        return out;
    }

    private static void add(List<ItemStack> out, Random rnd, ItemStack stack, double chance) {
        if (chance >= 1.0 || rnd.nextDouble() < chance) out.add(stack);
    }

    private static ItemStack shield() {
        net.minecraft.item.Item it = net.minecraft.item.Item.getByNameOrId("shield");
        return new ItemStack(it != null ? it : Items.iron_ingot);
    }
}
