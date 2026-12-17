package io.github.quiveee.purpir.datagen;

import io.github.quiveee.purpir.init.ModBlocks;
import io.github.quiveee.purpir.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.world.item.Items;


import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ULTRA_PURPLE_BLOCK.get())
                .pattern("MMM")
                .pattern("MMM")
                .pattern("MMM")
                .define('M', ModItems.PURPLE_MATTER.get())
                .unlockedBy("has_purple_matter", has(ModItems.PURPLE_MATTER.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.PURPLE_MATTER.get(), 9)
                .requires(ModBlocks.ULTRA_PURPLE_BLOCK.get())
                .unlockedBy("has_ultra_purple_block", has(ModBlocks.ULTRA_PURPLE_BLOCK.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.KRATIC_SOUL.get())
                .pattern(" P ")
                .pattern(" S ")
                .pattern("L U")
                .define('P', ModItems.PYRE_SOUL.get())
                .define('S', Items.NETHER_STAR)
                .define('L', ModItems.LUCIUS_SOUL.get())
                .define('U', ModItems.UNSTABLE_SOUL.get())

                .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
                .save(output);
    }
}
