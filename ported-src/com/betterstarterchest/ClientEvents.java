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
            // Add after vanilla has finished laying out its widgets so the
            // selector is not discarded by the screen's initialization.
            int x = Math.max(10, event.getGui().width - 180);
            event.addWidget(new Button(x, 30, 170, 20, label(), button -> {
                StarterTier.selected = StarterTier.selected.next();
                button.setMessage(label());
            }));
        }
    }
}
