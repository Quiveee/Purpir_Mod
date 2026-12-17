package io.github.quiveee.purpir.datagen;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.init.ModBlocks;
import io.github.quiveee.purpir.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.function.Supplier;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Purpir.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        generateFlatItem(ModItems.PURPLE_MATTER.get());
        generateFlatItem(ModItems.HARDENED_PURPLE_MATTER.get());
        generateFlatItem(ModItems.SUPREME_PURPLE_MATTER.get());
        generateFlatItem(ModItems.ULTRA_PURPLE_MATTER.get());
        generateFlatItem(ModItems.LUCIUS_SOUL.get());
        generateFlatItem(ModItems.UNSTABLE_SOUL.get());
        generateFlatItem(ModItems.COMPRESSED_BLUE_AURORA.get());
        generateFlatItem(ModItems.COMPRESSED_PURPLE_AURORA.get());
        generateFlatItem(ModItems.PYRE_SOUL.get());
        generateFlatItem(ModItems.KRATIC_SOUL.get());

        registerBlockItem(ModBlocks.ULTRA_PURPLE_BLOCK);
        registerBlockItem(ModBlocks.ULTRA_PURPLE_CASING);
        registerBlockItem(ModBlocks.CHAR_LOG);
        registerBlockItem(ModBlocks.CHAR_PLANK);
    }

    private void generateFlatItem(Item item) {
        String name = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).getPath();
        withExistingParent(name, "item/generated")
                .texture("layer0", modLoc("item/" + name));
    }


    private void registerBlockItem(Supplier<? extends Block> block) {
        String name = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
        withExistingParent(name, modLoc("block/" + name));
    }
}