package com.betterstarterchest;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BetterStarterChestClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof CreateWorldScreen)) {
                return;
            }

            // Bottom left, next to the Create New World / Cancel buttons.
            ButtonWidget button = ButtonWidget.builder(label(), b -> {
                StarterTier.selected = StarterTier.selected.next();
                b.setMessage(label());
            }).dimensions(8, scaledHeight - 28, 170, 20).build();

            Screens.getButtons(screen).add(button);
        });
    }

    private static Text label() {
        return Text.literal("Starter Chest: " + StarterTier.selected.label);
    }
}
