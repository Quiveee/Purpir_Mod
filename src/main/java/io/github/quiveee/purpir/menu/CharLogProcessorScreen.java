package io.github.quiveee.purpir.menu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CharLogProcessorScreen extends AbstractContainerScreen<CharLogProcessorMenu> {
    private static final int GUI_WIDTH = 200;
    private static final int GUI_HEIGHT = 166;

    public CharLogProcessorScreen(CharLogProcessorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = GUI_WIDTH;
        imageHeight = GUI_HEIGHT;
        inventoryLabelX = 19;
        inventoryLabelY = 75;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        // Classic Mekanism-style panel: bright face, dark frame, and beveled slots.
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF101010);
        graphics.fill(x + 1, y + 1, x + imageWidth - 1, y + imageHeight - 1, 0xFF858585);
        graphics.fill(x + 2, y + 2, x + imageWidth - 2, y + imageHeight - 2, 0xFFF4F4F4);
        graphics.fill(x + 3, y + 3, x + imageWidth - 3, y + imageHeight - 3, 0xFFBFBFBF);
        graphics.fill(x + 9, y + 18, x + imageWidth - 9, y + 72, 0xFFAAAAAA);
        graphics.fill(x + 10, y + 19, x + imageWidth - 10, y + 71, 0xFFC5C5C5);

        // Machine input and output slots.
        drawSlot(graphics, x + 43, y + 35);
        drawSlot(graphics, x + 79, y + 35);
        graphics.drawString(font, "→", x + 64, y + 40, 0xFF404040, false);

        // Turquoise Mekanism-style energy display, scaled to the 10,000 J capacity.
        int barX = x + 120;
        int barY = y + 35;
        int barWidth = 66;
        int barHeight = 30;
        graphics.fill(barX - 2, barY - 2, barX + barWidth + 2, barY + barHeight + 2, 0xFF333333);
        graphics.fill(barX - 1, barY - 1, barX + barWidth + 1, barY + barHeight + 1, 0xFFEAEAEA);
        graphics.fill(barX, barY, barX + barWidth, barY + barHeight, 0xFF5D5D5D);
        int stored = Math.max(0, Math.min(10_000, menu.storedHeat()));
        int filledHeight = stored * barHeight / 10_000;
        if (filledHeight > 0) {
            int fillTop = barY + barHeight - filledHeight;
            graphics.fill(barX, fillTop, barX + barWidth, barY + barHeight, 0xFF63D4A5);
            for (int lineY = fillTop + 2; lineY < barY + barHeight; lineY += 4) {
                graphics.fill(barX, lineY, barX + barWidth, lineY + 1, 0xFF78E1B8);
            }
        }
        for (int tickY = barY + 4; tickY < barY + barHeight; tickY += 6) {
            graphics.fill(barX, tickY, barX + 7, tickY + 1, 0xFF374B43);
        }
        graphics.fill(barX, barY + barHeight / 2, barX + barWidth, barY + barHeight / 2 + 1, 0xFF52675F);

        // Player inventory slots.
        for (int slot = 2; slot < menu.slots.size(); slot++) {
            var menuSlot = menu.slots.get(slot);
            drawSlot(graphics, x + menuSlot.x - 1, y + menuSlot.y - 1);
        }
        graphics.fill(x + 2, y + 2, x + imageWidth - 2, y + 3, 0xFFFFFFFF);
        graphics.fill(x + 2, y + 2, x + 3, y + imageHeight - 2, 0xFFFFFFFF);
        graphics.fill(x + 2, y + imageHeight - 3, x + imageWidth - 2, y + imageHeight - 2, 0xFF555555);
        graphics.fill(x + imageWidth - 3, y + 2, x + imageWidth - 2, y + imageHeight - 2, 0xFF555555);
    }

    private void drawSlot(GuiGraphics graphics, int x, int y) {
        graphics.fill(x, y, x + 18, y + 18, 0xFF222222);
        graphics.fill(x + 1, y + 1, x + 17, y + 17, 0xFF777777);
        graphics.fill(x + 2, y + 2, x + 16, y + 16, 0xFF999999);
        graphics.fill(x + 2, y + 2, x + 16, y + 3, 0xFFE8E8E8);
        graphics.fill(x + 2, y + 2, x + 3, y + 16, 0xFFE8E8E8);
        graphics.fill(x + 3, y + 15, x + 16, y + 16, 0xFF626262);
        graphics.fill(x + 15, y + 3, x + 16, y + 16, 0xFF626262);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, (imageWidth - font.width(title)) / 2, 5, 0xFF444444, false);
        graphics.drawString(font, Component.translatable("screen.purpir.char_log_processor.stored_joules"), 108, 22, 0xFF444444, false);
        graphics.drawString(font, menu.storedHeat() + " J", 108, 51, 0xFF333333, false);
        graphics.drawString(font, "Max: 10,000 J", 108, 61, 0xFF555555, false);
        graphics.drawString(font, Component.translatable("container.inventory"), inventoryLabelX, inventoryLabelY, 0xFF444444, false);
    }
}
