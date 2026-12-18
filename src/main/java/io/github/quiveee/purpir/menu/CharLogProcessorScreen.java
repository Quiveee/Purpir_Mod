package io.github.quiveee.purpir.menu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class CharLogProcessorScreen extends AbstractContainerScreen<CharLogProcessorMenu> {
    private static final int GUI_WIDTH = 176;
    private static final int GUI_HEIGHT = 166;
    private static final int MAX_PROCESS_TICKS = 20;
    private static final ResourceLocation FURNACE_TEXTURE =
            ResourceLocation.withDefaultNamespace("textures/gui/container/furnace.png");
    private static final ResourceLocation FURNACE_BURN_PROGRESS =
            ResourceLocation.withDefaultNamespace("container/furnace/burn_progress");

    public CharLogProcessorScreen(CharLogProcessorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = GUI_WIDTH;
        imageHeight = GUI_HEIGHT;
        titleLabelY = 6;
        inventoryLabelX = 8;
        inventoryLabelY = 72;
    }

    @Override
    protected void init() {
        super.init();
        titleLabelX = (imageWidth - font.width(title)) / 2;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(FURNACE_TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);

        // Reuse the plain furnace-panel pixel to cover its furnace-specific slots and arrow.
        graphics.blit(FURNACE_TEXTURE, leftPos + 8, topPos + 8, 160, 67,
                8.0F, 8.0F, 1, 1, 256, 256);

        // The machine slots use the vanilla inventory slot from the same texture.
        for (int index = 0; index < 2; index++) {
            var slot = menu.slots.get(index);
            graphics.blit(FURNACE_TEXTURE, leftPos + slot.x - 1, topPos + slot.y - 1,
                    7, 83, 18, 18);
        }

        int progressWidth = Math.max(0, Math.min(24,
                menu.processProgress() * 24 / MAX_PROCESS_TICKS));
        if (progressWidth > 0) {
            graphics.blitSprite(FURNACE_BURN_PROGRESS, 24, 16, 0, 0,
                    leftPos + 38, topPos + 36, progressWidth, 16);
        }

        // Mekanism-style Joule meter: only the meter itself is drawn, inside the vanilla frame.
        int barX = leftPos + 156;
        int barY = topPos + 18;
        int barHeight = 52;
        graphics.fill(barX, barY, barX + 10, barY + barHeight, 0xFF373737);
        graphics.fill(barX + 1, barY + 1, barX + 9, barY + barHeight - 1, 0xFF858585);
        int storedHeight = Math.max(0, Math.min(barHeight - 2,
                menu.storedHeat() * (barHeight - 2) / 10_000));
        if (storedHeight > 0) {
            graphics.fill(barX + 1, barY + barHeight - 1 - storedHeight,
                    barX + 9, barY + barHeight - 1, 0xFF55C99A);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, titleLabelX, titleLabelY, 0x404040, false);
        graphics.drawString(font, Component.translatable("container.inventory"),
                inventoryLabelX, inventoryLabelY, 0x404040, false);
        graphics.drawString(font, Component.translatable("screen.purpir.char_log_processor.stored_joules"),
                82, 21, 0x404040, false);
        graphics.drawString(font, menu.storedHeat() + " J", 86, 39, 0x404040, false);
        graphics.drawString(font, "Max: 10,000 J", 82, 52, 0x404040, false);
    }
}
