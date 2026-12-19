package com.deathpick;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.util.Constants;

public class DeathData {
    public static NBTTagCompound get(EntityPlayer player) {
        NBTTagCompound root = player.getEntityData();
        if (!root.hasKey(EntityPlayer.PERSISTED_NBT_TAG, Constants.NBT.TAG_COMPOUND)) {
            root.setTag(EntityPlayer.PERSISTED_NBT_TAG, new NBTTagCompound());
        }
        NBTTagCompound persisted = root.getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG);
        if (!persisted.hasKey(DeathPick.MODID, Constants.NBT.TAG_COMPOUND)) {
            persisted.setTag(DeathPick.MODID, new NBTTagCompound());
        }
        return persisted.getCompoundTag(DeathPick.MODID);
    }

    public static boolean hasPending(EntityPlayer player) {
        return get(player).hasKey("Pending", Constants.NBT.TAG_LIST);
    }

    public static List<ItemStack> readPending(NBTTagCompound d) {
        List<ItemStack> out = new ArrayList<ItemStack>();
        NBTTagList list = d.getTagList("Pending", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            ItemStack s = ItemStack.loadItemStackFromNBT(list.getCompoundTagAt(i));
            if (s != null) out.add(s);
        }
        return out;
    }

    public static void writePending(NBTTagCompound d, List<ItemStack> items) {
        NBTTagList list = new NBTTagList();
        for (ItemStack s : items) {
            list.appendTag(s.writeToNBT(new NBTTagCompound()));
        }
        d.setTag("Pending", list);
    }

    public static void clearPending(NBTTagCompound d) {
        d.removeTag("Pending");
        d.removeTag("Taken");
    }

    public static void dropAtDeathSpot(EntityPlayer player, List<ItemStack> items) {
        NBTTagCompound d = get(player);
        World w = DimensionManager.getWorld(d.getInteger("Dim"));
        if (w == null) w = player.worldObj;
        double x = d.getDouble("DX");
        double y = d.getDouble("DY");
        double z = d.getDouble("DZ");
        if (y < 1) {
            BlockPos sp = w.getSpawnPoint();
            x = sp.getX() + 0.5;
            y = sp.getY() + 1;
            z = sp.getZ() + 0.5;
        }
        w.getChunkFromBlockCoords(new BlockPos(x, y, z));
        for (ItemStack s : items) {
            EntityItem e = new EntityItem(w, x, y, z, s);
            e.setDefaultPickupDelay();
            w.spawnEntityInWorld(e);
        }
    }
}
