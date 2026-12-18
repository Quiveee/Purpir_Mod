package io.github.quiveee.purpir.menu;

import io.github.quiveee.purpir.common.block.CharLogProcessorBlockEntity;
import io.github.quiveee.purpir.init.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;

public class CharLogProcessorMenu extends AbstractContainerMenu {
    private final CharLogProcessorBlockEntity processor;
    private final ContainerLevelAccess access;
    private final DataSlot storedHeat;
    private final DataSlot processProgress;
    private int syncedStoredHeat;
    private int syncedProcessProgress;

    public CharLogProcessorMenu(int containerId, Inventory playerInventory, FriendlyByteBuf extraData) {
        this(containerId, playerInventory,
                playerInventory.player.level().getBlockEntity(extraData.readBlockPos()) instanceof CharLogProcessorBlockEntity be ? be : null);
    }

    public CharLogProcessorMenu(int containerId, Inventory playerInventory, CharLogProcessorBlockEntity processor) {
        super(ModMenus.CHAR_LOG_PROCESSOR.get(), containerId);
        this.processor = processor;
        this.storedHeat = new DataSlot() {
            @Override public int get() {
                if (CharLogProcessorMenu.this.processor != null
                        && CharLogProcessorMenu.this.processor.getLevel() != null
                        && !CharLogProcessorMenu.this.processor.getLevel().isClientSide) {
                    return CharLogProcessorMenu.this.processor.getStoredJoules();
                }
                return CharLogProcessorMenu.this.syncedStoredHeat;
            }

            @Override public void set(int value) {
                CharLogProcessorMenu.this.syncedStoredHeat = value;
            }
        };
        this.processProgress = new DataSlot() {
            @Override public int get() {
                if (CharLogProcessorMenu.this.processor != null
                        && CharLogProcessorMenu.this.processor.getLevel() != null
                        && !CharLogProcessorMenu.this.processor.getLevel().isClientSide) {
                    return CharLogProcessorMenu.this.processor.getProcessProgress();
                }
                return CharLogProcessorMenu.this.syncedProcessProgress;
            }

            @Override public void set(int value) {
                CharLogProcessorMenu.this.syncedProcessProgress = value;
            }
        };
        this.access = processor == null ? ContainerLevelAccess.NULL
                : ContainerLevelAccess.create(processor.getLevel(), processor.getBlockPos());
        Container inventory = processor == null ? new SimpleContainer(2) : processor.getItems();

        addSlot(new Slot(inventory, 0, 20, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return stack.is(ItemTags.LOGS); }
        });
        addSlot(new Slot(inventory, 1, 66, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(playerInventory, column + row * 9 + 9,
                        8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }
        addDataSlot(storedHeat);
        addDataSlot(processProgress);
    }

    public int storedHeat() { return storedHeat.get(); }
    public int processProgress() { return processProgress.get(); }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack original = slot.getItem();
        ItemStack copy = original.copy();

        if (index == 1) {
            if (!moveItemStackTo(original, 2, 38, true)) return ItemStack.EMPTY;
        } else if (index >= 2) {
            if (original.is(ItemTags.LOGS)) {
                if (!moveItemStackTo(original, 0, 1, false)) return ItemStack.EMPTY;
            } else if (index < 29) {
                if (!moveItemStackTo(original, 29, 38, false)) return ItemStack.EMPTY;
            } else if (!moveItemStackTo(original, 2, 29, false)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(original, 2, 38, true)) {
            return ItemStack.EMPTY;
        }

        if (original.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        if (original.getCount() == copy.getCount()) return ItemStack.EMPTY;
        slot.onTake(player, original);
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return processor != null && stillValid(access, player, ModBlocks.CHAR_LOG_PROCESSOR.get());
    }
}
