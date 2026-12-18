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
        inventoryLabelX = 8;
        inventoryLabelY = 72;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        // Keep the standard inventory-sized panel and slot treatment.
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF555555);
        graphics.fill(x + 1, y + 1, x + imageWidth - 1, y + imageHeight - 1, 0xFFC6C6C6);
        graphics.fill(x + 2, y + 2, x + imageWidth - 2, y + imageHeight - 2, 0xFFBFBFBF);

        // Machine input and output slots.
        drawSlot(graphics, x + 43, y + 35);
        drawSlot(graphics, x + 79, y + 35);
        graphics.drawString(font, "→", x + 64, y + 40, 0xFF555555, false);

        // Simple turquoise bar for the stored heat energy.
        int barX = x + 102;
        int barY = y + 36;
        int barWidth = 63;
        int barHeight = 10;
        graphics.fill(barX - 1, barY - 1, barX + barWidth + 1, barY + barHeight + 1, 0xFF333333);
        graphics.fill(barX, barY, barX + barWidth, barY + barHeight, 0xFF888888);
        int stored = Math.max(0, Math.min(10_000, menu.storedHeat()));
        int filledWidth = stored * barWidth / 10_000;
        if (filledWidth > 0) graphics.fill(barX, barY, barX + filledWidth, barY + barHeight, 0xFF55C99A);

        // Player inventory slots.
        for (int slot = 2; slot < menu.slots.size(); slot++) {
            var menuSlot = menu.slots.get(slot);
            drawSlot(graphics, x + menuSlot.x - 1, y + menuSlot.y - 1);
        }
        graphics.fill(x + 1, y + 1, x + imageWidth - 1, y + 2, 0xFFE6E6E6);
        graphics.fill(x + 1, y + 1, x + 2, y + imageHeight - 1, 0xFFE6E6E6);
    }

    private void drawSlot(GuiGraphics graphics, int x, int y) {
        graphics.fill(x, y, x + 18, y + 18, 0xFF373737);
        graphics.fill(x + 1, y + 1, x + 17, y + 17, 0xFFAAAAAA);
        graphics.fill(x + 2, y + 2, x + 16, y + 16, 0xFF888888);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, (imageWidth - font.width(title)) / 2, 5, 0xFF404040, false);
        graphics.drawString(font, Component.translatable("screen.purpir.char_log_processor.stored_joules"), 99, 20, 0xFF404040, false);
        graphics.drawString(font, menu.storedHeat() + " J", 102, 49, 0xFF333333, false);
        graphics.drawString(font, "Max: 10,000 J", 102, 59, 0xFF555555, false);
        graphics.drawString(font, Component.translatable("container.inventory"), inventoryLabelX, inventoryLabelY, 0xFF404040, false);
    }
}
