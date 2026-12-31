package com.betterstarterchest;

import net.minecraft.client.gui.screen.CreateWorldScreen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;

/** Adds the tier selector to the Create World screen. */
@Mod.EventBusSubscriber(modid = BetterStarterChest.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ClientEvents {
    private static String label() {
        return "Starter Chest: " + StarterTier.selected.label;
    }

    @SubscribeEvent
    public static void onInitGui(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof CreateWorldScreen) {
            // Post runs after the screen initializes; adding the widget in Pre
            // gets it cleared when Screen#setWorldAndResolution initializes.
            event.addWidget(new Button(10, 30, 170, 20, label(), button -> {
                StarterTier.selected = StarterTier.selected.next();
                button.setMessage(label());
            }));
        }
    }
}
