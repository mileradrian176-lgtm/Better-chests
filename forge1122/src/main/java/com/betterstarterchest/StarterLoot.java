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
            add(out,rnd,new ItemStack(Items.IRON_INGOT,16),1); add(out,rnd,new ItemStack(Items.STONE_PICKAXE),1);
            add(out,rnd,new ItemStack(Items.STONE_AXE),1); add(out,rnd,new ItemStack(Items.STONE_SHOVEL),1);
            add(out,rnd,new ItemStack(Items.STONE_SWORD),1); add(out,rnd,new ItemStack(Blocks.COBBLESTONE,32),1);
            add(out,rnd,new ItemStack(Items.COAL,16),1); add(out,rnd,new ItemStack(Blocks.TORCH,32),1);
            add(out,rnd,new ItemStack(Blocks.LOG,16,0),1); add(out,rnd,new ItemStack(Items.COOKED_BEEF,12),1);
            add(out,rnd,new ItemStack(Blocks.CRAFTING_TABLE),1); add(out,rnd,new ItemStack(Blocks.FURNACE),1);
            add(out,rnd,new ItemStack(Items.BUCKET),.5); add(out,rnd,new ItemStack(Items.SHIELD),.4);
            add(out,rnd,new ItemStack(Items.BOW),.3); add(out,rnd,new ItemStack(Items.ARROW,16),.3);
            add(out,rnd,new ItemStack(Items.TOTEM_OF_UNDYING),.05);
            if (rnd.nextDouble() < .01) { out.add(new ItemStack(Items.ELYTRA)); out.add(new ItemStack(Items.FIREWORKS,32)); }
        } else if (tier == StarterTier.BEST) {
            add(out,rnd,new ItemStack(Items.IRON_INGOT,32),1); add(out,rnd,new ItemStack(Items.IRON_PICKAXE),1);
            add(out,rnd,new ItemStack(Items.IRON_AXE),1); add(out,rnd,new ItemStack(Items.IRON_SHOVEL),1);
            add(out,rnd,new ItemStack(Items.IRON_SWORD),1); add(out,rnd,new ItemStack(Items.IRON_HELMET),1);
            add(out,rnd,new ItemStack(Items.IRON_CHESTPLATE),1); add(out,rnd,new ItemStack(Items.IRON_LEGGINGS),1);
            add(out,rnd,new ItemStack(Items.IRON_BOOTS),1); add(out,rnd,new ItemStack(Items.SHIELD),1);
            add(out,rnd,new ItemStack(Items.BUCKET),1); add(out,rnd,new ItemStack(Items.BOW),1);
            add(out,rnd,new ItemStack(Items.ARROW,32),1); add(out,rnd,new ItemStack(Items.COOKED_BEEF,32),1);
            add(out,rnd,new ItemStack(Blocks.TORCH,64),1); add(out,rnd,new ItemStack(Blocks.LOG,32,0),1);
            add(out,rnd,new ItemStack(Blocks.COBBLESTONE,64),1); add(out,rnd,new ItemStack(Items.COAL,32),1);
            add(out,rnd,new ItemStack(Blocks.CRAFTING_TABLE),1); add(out,rnd,new ItemStack(Blocks.FURNACE),1);
            add(out,rnd,new ItemStack(Items.DIAMOND,3),.2); add(out,rnd,new ItemStack(Items.DIAMOND_PICKAXE),.2);
            add(out,rnd,new ItemStack(Items.DIAMOND_SWORD),.2); add(out,rnd,new ItemStack(Items.GOLDEN_APPLE,3),.5);
            add(out,rnd,new ItemStack(Items.ENDER_PEARL,4),.3);
            add(out,rnd,new ItemStack(Items.TOTEM_OF_UNDYING),.05);
            if (rnd.nextDouble() < .10) { out.add(new ItemStack(Items.ELYTRA)); out.add(new ItemStack(Items.FIREWORKS,32)); }
        }
        return out;
    }
    private static void add(List<ItemStack> out, Random rnd, ItemStack stack, double chance) {
        if (chance >= 1.0 || rnd.nextDouble() < chance) out.add(stack);
    }
}
