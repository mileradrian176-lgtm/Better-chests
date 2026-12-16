package com.betterstarterchest;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** Adds the "Starter Chest" button to the Create World screen. */
@SideOnly(Side.CLIENT)
public class ClientEvents {
    private static final int BUTTON_ID = 1717;

    private static String label() {
        return "Starter Chest: " + StarterTier.selected.label;
    }

    @SubscribeEvent
    public void onInitGui(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiCreateWorld) {
            event.getButtonList().add(new GuiButton(BUTTON_ID, 8, 8, 170, 20, label()));
        }
    }

    @SubscribeEvent
    public void onButton(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (event.getGui() instanceof GuiCreateWorld && event.getButton().id == BUTTON_ID) {
            StarterTier.selected = StarterTier.selected.next();
            event.getButton().displayString = label();
            event.setCanceled(true);
        }
    }
}
