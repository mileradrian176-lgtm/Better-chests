package com.betterstarterchest;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BetterStarterChestClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof CreateWorldScreen) {
                screen.addDrawableChild(ButtonWidget.builder(label(), button -> {
                    StarterTier.selected = StarterTier.selected.next();
                    button.setMessage(label());
                }).dimensions(8,8,170,20).build());
            }
        });
    }
    private static Text label() { return Text.literal("Starter Chest: " + StarterTier.selected.label); }
}
