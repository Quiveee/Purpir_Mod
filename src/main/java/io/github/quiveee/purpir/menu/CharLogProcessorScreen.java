package io.github.quiveee.purpir.menu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CharLogProcessorScreen extends AbstractContainerScreen<CharLogProcessorMenu> {
    private static final int GUI_WIDTH = 176;
    private static final int GUI_HEIGHT = 166;

    public CharLogProcessorScreen(CharLogProcessorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = GUI_WIDTH;
        imageHeight = GUI_HEIGHT;
        inventoryLabelY = 72;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF292929);
        graphics.fill(x + 1, y + 1, x + imageWidth - 1, y + imageHeight - 1, 0xFF3C3C3C);
        graphics.fill(x + 7, y + 7, x + imageWidth - 7, y + 68, 0xFF252525);
        graphics.fill(x + 8, y + 8, x + imageWidth - 8, y + 67, 0xFF343434);

        // Machine input and output slots.
        drawSlot(graphics, x + 43, y + 34);
        drawSlot(graphics, x + 79, y + 34);
        graphics.drawString(font, "→", x + 64, y + 39, 0xFFD0D0D0, false);

        // Stored Joules meter, capped at 10,000 J.
        int barX = x + 105;
        int barY = y + 37;
        int barWidth = 59;
        graphics.fill(barX - 1, barY - 1, barX + barWidth + 1, barY + 11, 0xFF111111);
        graphics.fill(barX, barY, barX + barWidth, barY + 10, 0xFF4A2929);
        int stored = Math.max(0, Math.min(10_000, menu.storedHeat()));
        int filledWidth = stored * barWidth / 10_000;
        if (filledWidth > 0) graphics.fill(barX, barY, barX + filledWidth, barY + 10, 0xFFFF8A35);

        // Player inventory slots.
        for (int slot = 2; slot < menu.slots.size(); slot++) {
            var menuSlot = menu.slots.get(slot);
            drawSlot(graphics, x + menuSlot.x - 1, y + menuSlot.y - 1);
        }
        graphics.fill(x, y, x + imageWidth, y + 1, 0xFF111111);
        graphics.fill(x, y, x + 1, y + imageHeight, 0xFF111111);
        graphics.fill(x + imageWidth - 1, y, x + imageWidth, y + imageHeight, 0xFF111111);
        graphics.fill(x, y + imageHeight - 1, x + imageWidth, y + imageHeight, 0xFF111111);
    }

    private void drawSlot(GuiGraphics graphics, int x, int y) {
        graphics.fill(x, y, x + 18, y + 18, 0xFF151515);
        graphics.fill(x + 1, y + 1, x + 17, y + 17, 0xFF8B8B8B);
        graphics.fill(x + 2, y + 2, x + 16, y + 16, 0xFF373737);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, (imageWidth - font.width(title)) / 2, 5, 0xFFE6E6E6, false);
        graphics.drawString(font, Component.translatable("screen.purpir.char_log_processor.stored_joules"), 105, 23, 0xFFD0D0D0, false);
        graphics.drawString(font, menu.storedHeat() + " J", 105, 51, 0xFFE6E6E6, false);
        graphics.drawString(font, "Max: 10,000 J", 99, 59, 0xFFB8B8B8, false);
        graphics.drawString(font, Component.translatable("container.inventory"), inventoryLabelX, inventoryLabelY, 0xFFE6E6E6, false);
    }
}
