package io.github.quiveee.purpir.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.function.BiConsumer;

public class MobLootTableProvider implements LootTableSubProvider {

    // Adding a constructor that receives the lookup provider (needed for 1.21.1)
    public MobLootTableProvider(HolderLookup.Provider registries) {
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        // Leave empty for now since mob loot is handled down the line

    }
}
