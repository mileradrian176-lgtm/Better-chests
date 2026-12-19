package com.deathpick;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;

public class DeathEvents {
    public static final int PERIOD = 4;
    public static final int MAX_PICKS = 5;
    private final Map<UUID, Integer> openDelay = new HashMap<UUID, Integer>();

    @SubscribeEvent
    public void onDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        NBTTagCompound d = DeathData.get(player);

        if (DeathData.hasPending(player)) {
            DeathData.dropAtDeathSpot(player, DeathData.readPending(d));
            DeathData.clearPending(d);
        }

        int deaths = d.getInteger("Deaths") + 1;
        d.setInteger("Deaths", deaths);
        d.setBoolean("Eligible", (deaths - 1) % PERIOD == 0);
    }

    @SubscribeEvent
    public void onDrops(LivingDropsEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        NBTTagCompound d = DeathData.get(player);
        if (!d.getBoolean("Eligible")) return;
        d.setBoolean("Eligible", false);

        List<EntityItem> drops = event.getDrops();
        if (drops.isEmpty() || drops.size() > ChoiceContainer.SIZE) return;

        java.util.ArrayList<ItemStack> items = new java.util.ArrayList<ItemStack>();
        for (EntityItem e : drops) {
            ItemStack s = e.getEntityItem();
            if (s != null) items.add(s.copy());
        }
        if (items.isEmpty()) return;

        DeathData.writePending(d, items);
        d.setInteger("Taken", 0);
        d.setDouble("DX", player.posX);
        d.setDouble("DY", player.posY);
        d.setDouble("DZ", player.posZ);
        d.setInteger("Dim", player.dimension);
        event.setCanceled(true);
    }

    @SubscribeEvent
    public void onClone(net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        NBTTagCompound oldRoot = event.getOriginal().getEntityData();
        if (oldRoot.hasKey(EntityPlayer.PERSISTED_NBT_TAG)) {
            event.getEntityPlayer().getEntityData().setTag(EntityPlayer.PERSISTED_NBT_TAG,
                    oldRoot.getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG).copy());
        }
    }

    @SubscribeEvent
    public void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        queue(event.player);
    }

    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        queue(event.player);
    }

    private void queue(EntityPlayer player) {
        if (player instanceof EntityPlayerMP && DeathData.hasPending(player)) {
            openDelay.put(player.getUniqueID(), 20);
        }
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side != Side.SERVER) return;
        if (!(event.player instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP) event.player;

        Integer left = openDelay.get(player.getUniqueID());
        if (left != null) {
            if (left > 1) {
                openDelay.put(player.getUniqueID(), left - 1);
            } else {
                openDelay.remove(player.getUniqueID());
                if (DeathData.hasPending(player) && player.openContainer == player.inventoryContainer) {
                    player.openGui(DeathPick.instance, GuiHandler.CHOICE_GUI, player.worldObj,
                            (int) player.posX, (int) player.posY, (int) player.posZ);
                }
            }
        }

        if (player.openContainer instanceof ChoiceContainer
                && ((ChoiceContainer) player.openContainer).finished) {
            player.closeScreen();
        }
    }
}
