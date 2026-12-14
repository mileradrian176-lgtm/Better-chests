package com.betterstarterchest;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.util.registry.RegistryKey;
import net.minecraft.util.registry.RegistryKeys;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class BetterStarterChest implements ModInitializer {
    @Override public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(this::onServerStarted);
    }

    private void onServerStarted(MinecraftServer server) {
        if (!server.isSingleplayer()) return;
        ServerWorld world = server.getOverworld();
        if (world.getTime() > 40L) return;
        StarterTier tier = StarterTier.selected;
        BlockPos spawn = world.getSpawnPos();
        int[][] offsets = {{2,0},{-2,0},{0,2},{0,-2},{3,3},{-3,-3},{3,-3},{-3,3}};
        BlockPos chosen = null;
        for (int[] o : offsets) {
            BlockPos p = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                    new BlockPos(spawn.getX()+o[0], spawn.getY(), spawn.getZ()+o[1]));
            if (world.isAir(p) && world.getBlockState(p.down()).isSolidBlock(world,p.down())) { chosen=p; break; }
            if (chosen == null) chosen=p;
        }
        if (chosen == null || !world.getBlockState(chosen).isAir()) return;
        world.setBlockState(chosen, Blocks.CHEST.getDefaultState());
        if (!(world.getBlockEntity(chosen) instanceof ChestBlockEntity chest)) return;

        Random random = new Random(world.getRandom().nextLong());
        List<ItemStack> loot = new ArrayList<>();
        if (tier == StarterTier.NORMAL) {
            RegistryKey<LootTable> key = RegistryKey.of(RegistryKeys.LOOT_TABLE,
                    new Identifier("chests/spawn_bonus_chest"));
            LootTable table = world.getServer().getLootManager().getLootTable(key);
            loot.addAll(table.generateLoot(new net.minecraft.loot.context.LootContextParameterSet.Builder(world)
                    .add(net.minecraft.loot.context.LootContextParameters.ORIGIN, net.minecraft.util.math.Vec3d.ofCenter(chosen))
                    .build(net.minecraft.loot.context.LootContextTypes.CHEST), random));
            if (random.nextDouble() < 0.001) { loot.add(new ItemStack(Items.ELYTRA)); loot.add(new ItemStack(Items.FIREWORK_ROCKET,32)); }
        } else {
            loot.addAll(StarterLoot.roll(tier, random));
        }
        List<Integer> slots = new ArrayList<>();
        for (int i=0;i<chest.size();i++) slots.add(i);
        Collections.shuffle(slots,random);
        for (int i=0;i<loot.size() && i<slots.size();i++) chest.setStack(slots.get(i),loot.get(i));
        chest.markDirty();
        StarterTier.selected = StarterTier.NORMAL;
    }
}
