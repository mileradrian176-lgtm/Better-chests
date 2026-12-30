package com.betterstarterchest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import net.minecraft.block.Blocks;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.ChestTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Direction;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.World;
import net.minecraft.world.gen.Heightmap;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.event.server.FMLServerStartedEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;

@Mod(BetterStarterChest.MODID)
public class BetterStarterChest {
    public static final String MODID = "betterstarterchest";

    public BetterStarterChest() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverStarted);
    }

    private void serverStarted(FMLServerStartedEvent event) {
        MinecraftServer server = event.getServer();
        if (server == null || !server.isSinglePlayer()) return;

        ServerWorld world = DimensionManager.getWorld(server, DimensionType.OVERWORLD, false, false);
        if (world == null || world.getGameTime() > 40L) return;

        StarterTier tier = StarterTier.selected;
        BlockPos pos = findSpot(world, world.getSpawnPoint());
        if (pos == null || world.getBlockState(pos).getBlock() == Blocks.CHEST) return;

        world.setBlockState(pos, Blocks.CHEST.getDefaultState(), 3);
        TileEntity te = world.getTileEntity(pos);
        if (!(te instanceof ChestTileEntity)) return;
        ChestTileEntity chest = (ChestTileEntity) te;

        long seed = world.rand.nextLong();
        if (tier == StarterTier.NORMAL) {
            chest.setLootTable(new ResourceLocation("minecraft", "chests/spawn_bonus_chest"), seed);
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
        for (int[] offset : offsets) {
            int x = spawn.getX() + offset[0];
            int z = spawn.getZ() + offset[1];
            BlockPos pos = world.getHeight(Heightmap.Type.MOTION_BLOCKING, new BlockPos(x, 0, z));
            if (fallback == null) fallback = pos;
            BlockPos below = pos.down();
            BlockState belowState = world.getBlockState(below);
            if (world.isAirBlock(pos) && belowState.isSolidSide(world, below, Direction.UP)) return pos;
        }
        return fallback;
    }
}
