package io.github.quiveee.purpir.common.block;

import io.github.quiveee.purpir.init.ModBlockEntities;
import io.github.quiveee.purpir.init.ModItems;
import mekanism.api.heat.HeatAPI;
import mekanism.api.heat.IHeatCapacitor;
import mekanism.api.heat.IMekanismHeatHandler;
import mekanism.common.capabilities.heat.BasicHeatCapacitor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.MenuProvider;
import net.minecraft.network.chat.Component;
import io.github.quiveee.purpir.menu.CharLogProcessorMenu;

import java.util.List;

public class CharLogProcessorBlockEntity extends BlockEntity implements IMekanismHeatHandler, MenuProvider {
    private static final double HEAT_PER_LOG = 500.0D;
    public static final int MAX_STORED_JOULES = 10_000;
    private final SimpleContainer inventory = new SimpleContainer(2) {
        @Override public boolean canPlaceItem(int slot, ItemStack stack) {
            return slot == 0 ? stack.is(ItemTags.LOGS) : stack.isEmpty();
        }
        @Override public void setChanged() { super.setChanged(); CharLogProcessorBlockEntity.this.setChanged(); }
    };
    private final BoundedHeatCapacitor heatCapacitor = new BoundedHeatCapacitor();
    private int processTicks;

    public CharLogProcessorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CHAR_LOG_PROCESSOR.get(), pos, state);
    }

    public Container getItems() { return inventory; }

    public int getStoredJoules() {
        double ambientHeat = HeatAPI.AMBIENT_TEMP * heatCapacitor.getHeatCapacity();
        return (int) Math.max(0, Math.min(MAX_STORED_JOULES, Math.floor(heatCapacitor.getHeat() - ambientHeat)));
    }

    public int getProcessProgress() { return processTicks; }

    @Override
    public Component getDisplayName() { return Component.translatable("block.purpir.char_log_processor"); }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CharLogProcessorMenu(containerId, playerInventory, this);
    }

    private class BoundedHeatCapacitor extends BasicHeatCapacitor {
        private BoundedHeatCapacitor() {
            super(1.0D, 1.0D, 1.0D, () -> HeatAPI.AMBIENT_TEMP, CharLogProcessorBlockEntity.this::setChanged);
        }

        @Override
        public void update() {
            super.update();
            double maximum = HeatAPI.AMBIENT_TEMP * getHeatCapacity() + MAX_STORED_JOULES;
            if (getHeat() > maximum) setHeat(maximum);
        }
    }

    @Override
    public List<IHeatCapacitor> getHeatCapacitors(Direction side) { return List.of(heatCapacitor); }

    @Override
    public void onContentsChanged() { setChanged(); }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", inventory.createTag(registries));
        tag.put("Heat", heatCapacitor.serializeNBT(registries));
        tag.putInt("ProcessTicks", processTicks);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) inventory.fromTag(tag.getList("Inventory", 10), registries);
        if (tag.contains("Heat")) heatCapacitor.deserializeNBT(registries, tag.getCompound("Heat"));
        processTicks = tag.getInt("ProcessTicks");
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CharLogProcessorBlockEntity machine) {
        if (machine.heatCapacitor instanceof BasicHeatCapacitor basicHeatCapacitor) {
            basicHeatCapacitor.update();
        }
        if (level.isClientSide || !machine.inventory.getItem(0).is(ItemTags.LOGS)) return;
        ItemStack output = machine.inventory.getItem(1);
        if (!output.isEmpty() && (!ItemStack.isSameItem(output, ModItems.CHAR_LOG_ITEM.get().getDefaultInstance())
                || output.getCount() >= output.getMaxStackSize())) return;

        // Heat is measured above the capacitor's ambient baseline.
        double storedHeat = machine.heatCapacitor.getHeat() - HeatAPI.AMBIENT_TEMP * machine.heatCapacitor.getHeatCapacity();
        if (storedHeat + 1.0E-6 < HEAT_PER_LOG) return;
        machine.processTicks++;
        if (machine.processTicks >= 20) {
            machine.processTicks = 0;
            machine.heatCapacitor.setHeat(machine.heatCapacitor.getHeat() - HEAT_PER_LOG);
            machine.inventory.removeItem(0, 1);
            if (output.isEmpty()) machine.inventory.setItem(1, ModItems.CHAR_LOG_ITEM.get().getDefaultInstance());
            else output.grow(1);
            machine.inventory.setChanged();
            level.sendBlockUpdated(pos, state, state, 3);
        }
    }
}
