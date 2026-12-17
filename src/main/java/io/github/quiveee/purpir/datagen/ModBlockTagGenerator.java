package io.github.quiveee.purpir.datagen;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Purpir.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.ULTRA_PURPLE_BLOCK.get())
                .add(ModBlocks.ULTRA_PURPLE_CASING.get());
        this.tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.CHAR_LOG.get())
                .add(ModBlocks.CHAR_PLANK.get());
    }
}
