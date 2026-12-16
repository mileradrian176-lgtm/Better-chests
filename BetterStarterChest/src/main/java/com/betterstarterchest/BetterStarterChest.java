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
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.relauncher.Side;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Mod(modid = BetterStarterChest.MODID, name = "Better Starter Chest", version = "1.0.0",
        acceptedMinecraftVersions = "[1.9]")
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
        WorldServer world = server.worldServerForDimension(0);
        if (world.getTotalWorldTime() > 40L) return;

        StarterTier tier = StarterTier.selected;
        BlockPos pos = findSpot(world, world.getSpawnPoint());
        if (world.getBlockState(pos).getBlock() == Blocks.chest) return;

        world.setBlockState(pos, Blocks.chest.getDefaultState());
        TileEntity te = world.getTileEntity(pos);
        if (!(te instanceof TileEntityChest)) return;
        TileEntityChest chest = (TileEntityChest) te;

        long seed = world.rand.nextLong();
        if (tier == StarterTier.NORMAL) {
            try {
                fillBonus(world, chest, new Random(seed));
            } catch (Exception e) {
                e.printStackTrace();
            }
            chest.markDirty();
        } else {
            Random rnd = new Random(seed);
            List<ItemStack> items = StarterLoot.roll(tier, rnd);
            List<Integer> slots = new ArrayList<Integer>();
            for (int i = 0; i < chest.getSizeInventory(); i++) slots.add(i);
            Collections.shuffle(slots, rnd);
            for (int i = 0; i < items.size() && i < slots.size(); i++) {
                chest.setInventorySlotContents(slots.get(i), items.get(i));
            }
            chest.markDirty();
        }
        StarterTier.selected = StarterTier.NORMAL;
    }

    private static BlockPos findSpot(World world, BlockPos spawn) {
        int[][] offsets = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}, {3, 3}, {-3, -3}, {3, -3}, {-3, 3}};
        BlockPos fallback = null;
        for (int[] o : offsets) {
            int x = spawn.getX() + o[0], z = spawn.getZ() + o[1];
            BlockPos pos = world.getTopSolidOrLiquidBlock(new BlockPos(x, 0, z));
            if (fallback == null) fallback = pos;
            BlockPos below = pos.down();
            IBlockState belowState = world.getBlockState(below);
            if (world.isAirBlock(pos) && belowState.getBlock().isSideSolid(belowState, world, below, EnumFacing.UP)) return pos;
        }
        return fallback;
    }

    private static void fillBonus(WorldServer world, TileEntityChest chest, Random rnd) throws Exception {
        Object manager = null;
        for (java.lang.reflect.Method m : world.getClass().getMethods()) {
            if (m.getParameterTypes().length == 0 &&
                    m.getReturnType() == net.minecraft.world.storage.loot.LootTableManager.class) {
                manager = m.invoke(world);
                break;
            }
        }
        LootTable table = null;
        ResourceLocation location = new ResourceLocation("minecraft", "chests/spawn_bonus_chest");
        for (java.lang.reflect.Method m : manager.getClass().getMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (p.length == 1 && p[0] == ResourceLocation.class && m.getReturnType() == LootTable.class) {
                table = (LootTable) m.invoke(manager, location);
                break;
            }
        }
        if (table == null) throw new IllegalStateException("Could not find vanilla bonus chest loot table");
        LootContext.Builder builder = new LootContext.Builder(world);
        LootContext ctx = null;
        for (java.lang.reflect.Method m : builder.getClass().getMethods()) {
            if (m.getParameterTypes().length == 0 && m.getReturnType() == LootContext.class) {
                ctx = (LootContext) m.invoke(builder);
                break;
            }
        }
        for (java.lang.reflect.Method m : table.getClass().getMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (p.length == 3 && p[0] == net.minecraft.inventory.IInventory.class &&
                    p[1] == Random.class && p[2] == LootContext.class) {
                m.invoke(table, chest, rnd, ctx);
                return;
            }
        }
    }
}
