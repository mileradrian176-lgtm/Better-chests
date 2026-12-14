package com.betterstarterchest;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class StarterLoot {
    private StarterLoot() {}
    public static List<ItemStack> roll(StarterTier tier, Random r) {
        List<ItemStack> out = new ArrayList<>();
        if (tier == StarterTier.BETTER) {
            add(out,r,Items.IRON_INGOT,16,1); add(out,r,Items.STONE_PICKAXE,1,1);
            add(out,r,Items.STONE_AXE,1,1); add(out,r,Items.STONE_SHOVEL,1,1);
            add(out,r,Items.STONE_SWORD,1,1); add(out,r,Items.COBBLESTONE,32,1);
            add(out,r,Items.COAL,16,1); add(out,r,Items.TORCH,32,1);
            add(out,r,Items.OAK_LOG,16,1); add(out,r,Items.COOKED_BEEF,12,1);
            add(out,r,Items.CRAFTING_TABLE,1,1); add(out,r,Items.FURNACE,1,1);
            add(out,r,Items.BUCKET,1,.5); add(out,r,Items.SHIELD,1,.4);
            add(out,r,Items.BOW,1,.3); add(out,r,Items.ARROW,16,.3);
            add(out,r,Items.TOTEM_OF_UNDYING,1,.05);
            if(r.nextDouble()<.01){out.add(new ItemStack(Items.ELYTRA));out.add(new ItemStack(Items.FIREWORK_ROCKET,32));}
        } else if (tier == StarterTier.BEST) {
            add(out,r,Items.IRON_INGOT,32,1); add(out,r,Items.IRON_PICKAXE,1,1);
            add(out,r,Items.IRON_AXE,1,1); add(out,r,Items.IRON_SHOVEL,1,1);
            add(out,r,Items.IRON_SWORD,1,1); add(out,r,Items.IRON_HELMET,1,1);
            add(out,r,Items.IRON_CHESTPLATE,1,1); add(out,r,Items.IRON_LEGGINGS,1,1);
            add(out,r,Items.IRON_BOOTS,1,1); add(out,r,Items.SHIELD,1,1);
            add(out,r,Items.BUCKET,1,1); add(out,r,Items.BOW,1,1);
            add(out,r,Items.ARROW,32,1); add(out,r,Items.COOKED_BEEF,32,1);
            add(out,r,Items.TORCH,64,1); add(out,r,Items.OAK_LOG,32,1);
            add(out,r,Items.COBBLESTONE,64,1); add(out,r,Items.COAL,32,1);
            add(out,r,Items.CRAFTING_TABLE,1,1); add(out,r,Items.FURNACE,1,1);
            add(out,r,Items.DIAMOND,3,.2); add(out,r,Items.DIAMOND_PICKAXE,1,.2);
            add(out,r,Items.DIAMOND_SWORD,1,.2); add(out,r,Items.GOLDEN_APPLE,3,.5);
            add(out,r,Items.ENDER_PEARL,4,.3); add(out,r,Items.TOTEM_OF_UNDYING,1,.05);
            if(r.nextDouble()<.10){out.add(new ItemStack(Items.ELYTRA));out.add(new ItemStack(Items.FIREWORK_ROCKET,32));}
        }
        return out;
    }
    private static void add(List<ItemStack> out,Random r,net.minecraft.item.Item item,int count,double chance) {
        if(chance>=1 || r.nextDouble()<chance) out.add(new ItemStack(item,count));
    }
}
