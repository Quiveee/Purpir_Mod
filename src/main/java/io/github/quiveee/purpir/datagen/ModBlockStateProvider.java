package io.github.quiveee.purpir.datagen;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Purpir.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        // Example registration for your log block (assuming it extends RotatedPillarBlock)
        // logBlock((net.minecraft.world.level.block.RotatedPillarBlock) ModBlocks.CHAR_LOG.get());

        // Or if it's a normal solid block:
        // simpleBlock(ModBlocks.CHAR_LOG.get());
        simpleBlock(ModBlocks.CHAR_LOG.get());
        simpleBlock(ModBlocks.CHAR_PLANK.get());

        simpleBlock(ModBlocks.ULTRA_PURPLE_BLOCK.get());
        simpleBlock(ModBlocks.ULTRA_PURPLE_CASING.get());
    }
}
