package com.deathpick;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ChoiceGui extends GuiContainer {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("textures/gui/container/generic_54.png");

    public ChoiceGui(ChoiceContainer container) {
        super(container);
        this.ySize = 17 + ChoiceContainer.ROWS * 18 + 7;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRendererObj.drawString("Pick " + DeathEvents.MAX_PICKS + " items to keep (Esc = drop rest)", 8, 6, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(TEXTURE);
        int x = (width - xSize) / 2;
        int y = (height - ySize) / 2;
        drawTexturedModalRect(x, y, 0, 0, xSize, ChoiceContainer.ROWS * 18 + 17);
        drawTexturedModalRect(x, y + ChoiceContainer.ROWS * 18 + 17, 0, 215, xSize, 7);
    }
}
