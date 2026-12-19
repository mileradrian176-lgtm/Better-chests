package com.deathpick;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentString;

public class ChoiceContainer extends Container {
    public static final int ROWS = 5;
    public static final int SIZE = ROWS * 9;

    private final InventoryBasic inv = new InventoryBasic("Death Pick", false, SIZE);
    public boolean finished = false;
    private int taken = 0;

    public ChoiceContainer(EntityPlayer player) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < 9; c++) {
                addSlotToContainer(new Slot(inv, r * 9 + c, 8 + c * 18, 18 + r * 18));
            }
        }
        if (!player.worldObj.isRemote) {
            NBTTagCompound d = DeathData.get(player);
            List<ItemStack> items = DeathData.readPending(d);
            for (int i = 0; i < items.size() && i < SIZE; i++) {
                inv.setInventorySlotContents(i, items.get(i));
            }
            taken = d.getInteger("Taken");
            if (taken >= DeathEvents.MAX_PICKS) finished = true;
        }
    }

    private List<ItemStack> remaining() {
        List<ItemStack> out = new ArrayList<ItemStack>();
        for (int i = 0; i < SIZE; i++) {
            ItemStack s = inv.getStackInSlot(i);
            if (s != null) out.add(s);
        }
        return out;
    }

    @Override
    public ItemStack slotClick(int slotId, int dragType, ClickType clickType, EntityPlayer player) {
        if (player.worldObj.isRemote || finished) return null;
        if (slotId < 0 || slotId >= SIZE) return null;
        if (clickType != ClickType.PICKUP && clickType != ClickType.QUICK_MOVE) return null;

        Slot slot = (Slot) inventorySlots.get(slotId);
        ItemStack stack = slot.getStack();
        if (stack == null) return null;

        if (!player.inventory.addItemStackToInventory(stack.copy())) {
            player.addChatMessage(new TextComponentString("Your inventory is full!"));
            return null;
        }
        slot.putStack(null);
        taken++;

        NBTTagCompound d = DeathData.get(player);
        DeathData.writePending(d, remaining());
        d.setInteger("Taken", taken);

        player.addChatMessage(new TextComponentString("Kept " + stack.getDisplayName()
                + " (" + taken + "/" + DeathEvents.MAX_PICKS + ")"));
        if (taken >= DeathEvents.MAX_PICKS) finished = true;
        detectAndSendChanges();
        return null;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        return null;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return true;
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        super.onContainerClosed(player);
        if (player.worldObj.isRemote) return;
        NBTTagCompound d = DeathData.get(player);
        if (!DeathData.hasPending(player)) return;

        List<ItemStack> rest = remaining();
        if (!rest.isEmpty()) {
            DeathData.dropAtDeathSpot(player, rest);
            player.addChatMessage(new TextComponentString("The rest of your items dropped where you died."));
        }
        DeathData.clearPending(d);
    }
}
