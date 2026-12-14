package com.betterstarterchest;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.relauncher.Side;
import java.util.*;

@Mod(modid = BetterStarterChest.MODID, name = "Better Starter Chest", version = "1.0.1", acceptedMinecraftVersions = "[1.12.2]")
public class BetterStarterChest {
    public static final String MODID = "betterstarterchest";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        if (event.getSide() == Side.CLIENT) MinecraftForge.EVENT_BUS.register(new ClientEvents());
    }

    @Mod.EventHandler
    public void serverStarted(FMLServerStartedEvent event) {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null || !server.isSinglePlayer()) return;
        World world = server.getWorld(0);
        if (world == null || world.getTotalWorldTime() > 40L) return;
        StarterTier tier = StarterTier.selected;
        BlockPos pos = findSpot(world, world.getSpawnPoint());
        if (pos == null || world.getBlockState(pos).getBlock() == Blocks.CHEST) return;
        if (!world.setBlockState(pos, Blocks.CHEST.getDefaultState())) return;
        TileEntity te = world.getTileEntity(pos);
        if (!(te instanceof TileEntityChest)) return;
        TileEntityChest chest = (TileEntityChest) te;
        long seed = world.rand.nextLong();
        List<ItemStack> items;
        Random lootRandom = new Random(seed);
        if (tier == StarterTier.NORMAL) {
            LootTable table = world.getLootTableManager().getLootTableFromLocation(
                    new ResourceLocation("minecraft", "chests/spawn_bonus_chest"));
            LootContext context = new LootContext.Builder((WorldServer) world).withLuck(0.0F).build();
            items = table.generateLootForPools(lootRandom, context);
            if (lootRandom.nextDouble() < 0.001D) {
                items.add(new ItemStack(net.minecraft.init.Items.ELYTRA));
                items.add(new ItemStack(net.minecraft.init.Items.FIREWORKS, 32));
            }
        } else {
            items = StarterLoot.roll(tier, lootRandom);
        }
        List<Integer> slots = new ArrayList<Integer>();
        for (int i=0; i<chest.getSizeInventory(); i++) slots.add(i);
        Collections.shuffle(slots, lootRandom);
        for (int i=0; i<items.size() && i<slots.size(); i++) chest.setInventorySlotContents(slots.get(i), items.get(i));
        chest.markDirty();
        StarterTier.selected = StarterTier.NORMAL;
    }

    private static BlockPos findSpot(World world, BlockPos spawn) {
        int[][] offsets={{2,0},{-2,0},{0,2},{0,-2},{3,3},{-3,-3},{3,-3},{-3,3}};
        BlockPos fallback=null;
        for (int[] o:offsets) {
            BlockPos pos=world.getTopSolidOrLiquidBlock(new BlockPos(spawn.getX()+o[0],0,spawn.getZ()+o[1]));
            if (fallback==null) fallback=pos;
            BlockPos below=pos.down(); IBlockState state=world.getBlockState(below);
            if (world.isAirBlock(pos) && state.getBlock().isSideSolid(state,world,below,EnumFacing.UP)) return pos;
        }
        return fallback;
    }
}
