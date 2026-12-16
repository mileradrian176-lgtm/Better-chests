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
        if (event.getSide() == Side.CLIENT) {
            MinecraftForge.EVENT_BUS.register(new ClientEvents());
        }
    }

    @Mod.EventHandler
    public void serverStarted(FMLServerStartedEvent event) {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        // Only for singleplayer worlds, and only for brand new worlds (time ~ 0)
        if (server == null || !server.isSinglePlayer()) return;
        WorldServer world = server.worldServerForDimension(0);
        if (world.getTotalWorldTime() > 40L) return;

        StarterTier tier = StarterTier.selected;
        BlockPos pos = findSpot(world, world.getSpawnPoint());
        if (world.getBlockState(pos).getBlock() == Blocks.chest) return; // already placed

        world.setBlockState(pos, Blocks.chest.getDefaultState());
        TileEntity te = world.getTileEntity(pos);
        if (!(te instanceof TileEntityChest)) return;
        TileEntityChest chest = (TileEntityChest) te;

        long seed = world.rand.nextLong();
        if (tier == StarterTier.NORMAL) {
            // normal = the same loot as Minecraft's own bonus chest
            LootTable table = world.getLootTableManager()
                    .getLootTableFromLocation(new ResourceLocation("minecraft", "chests/spawn_bonus_chest"));
            LootContext ctx = new LootContext.Builder(world).build();
            table.fillInventory(chest, new Random(seed), ctx);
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

        StarterTier.selected = StarterTier.NORMAL; // reset for the next world
    }

    private static BlockPos findSpot(World world, BlockPos spawn) {
        int[][] offsets = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}, {3, 3}, {-3, -3}, {3, -3}, {-3, 3}};
        BlockPos fallback = null;
        for (int[] o : offsets) {
            int x = spawn.getX() + o[0];
            int z = spawn.getZ() + o[1];
            BlockPos pos = world.getTopSolidOrLiquidBlock(new BlockPos(x, 0, z));
            if (fallback == null) fallback = pos;
            BlockPos below = pos.down();
            IBlockState belowState = world.getBlockState(below);
            if (world.isAirBlock(pos)
                    && belowState.getBlock().isSideSolid(belowState, world, below, EnumFacing.UP)) {
                return pos;
            }
        }
        return fallback;
    }
}
