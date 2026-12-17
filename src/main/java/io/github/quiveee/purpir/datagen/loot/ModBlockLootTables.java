package io.github.quiveee.purpir.datagen.loot;

import io.github.quiveee.purpir.init.ModBlocks;
import io.github.quiveee.purpir.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Collections;
import java.util.stream.Collectors;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables(HolderLookup.Provider registries) {
        super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        // Standard blocks drop themselves
        this.dropSelf(ModBlocks.ULTRA_PURPLE_BLOCK.get());
        this.dropSelf(ModBlocks.ULTRA_PURPLE_CASING.get());
        this.dropSelf(ModBlocks.CHAR_LOG.get());
        this.dropSelf(ModBlocks.CHAR_PLANK.get());

        // Example: If you add an Ore block later, you can make it drop an item like this:
        // this.add(ModBlocks.PURPIR_ORE.get(), block -> createOreDrop(block, ModItems.PURPLE_MATTER.get()));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        // Automatically makes sure all blocks you registered are accounted for
        return ModBlocks.BLOCKS.getEntries().stream().map(net.neoforged.neoforge.registries.DeferredHolder::get).collect(Collectors.toList());
    }
}
