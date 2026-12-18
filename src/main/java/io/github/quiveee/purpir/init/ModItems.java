package io.github.quiveee.purpir.init;

import io.github.quiveee.purpir.Purpir;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Purpir.MODID);

    // Block Item Representations
    public static final DeferredItem<BlockItem> ULTRA_PURPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ULTRA_PURPLE_BLOCK);
    public static final DeferredItem<BlockItem> ULTRA_PURPLE_CASING_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ULTRA_PURPLE_CASING);
    public static final DeferredItem<BlockItem> CHAR_LOG_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CHAR_LOG);
    public static final DeferredItem<BlockItem> CHAR_PLANK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CHAR_PLANK);
    public static final DeferredItem<BlockItem> CHAR_LOG_PROCESSOR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CHAR_LOG_PROCESSOR);

    // Resource Materials
    public static final DeferredItem<Item> ULTRA_PURPLE_MATTER = ITEMS.register("ultra_purple_matter",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    public static final DeferredItem<Item> SUPREME_PURPLE_MATTER = ITEMS.register("supreme_purple_matter",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> PURPLE_MATTER = ITEMS.register("purple_matter",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> HARDENED_PURPLE_MATTER = ITEMS.register("hardened_purple_matter",
            () -> new Item(new Item.Properties()));

    // Custom Souls & Essences
    public static final DeferredItem<Item> LUCIUS_SOUL = ITEMS.register("lucius_soul",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> UNSTABLE_SOUL = ITEMS.register("unstable_soul",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COMPRESSED_BLUE_AURORA = ITEMS.register("compressed_blue_aurora",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COMPRESSED_PURPLE_AURORA = ITEMS.register("compressed_purple_aurora",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PYRE_SOUL = ITEMS.register("pyre_soul",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> KRATIC_SOUL = ITEMS.register("kratic_soul",
            () -> new Item(new Item.Properties()));

}
