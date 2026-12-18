package io.github.quiveee.purpir.init;

import io.github.quiveee.purpir.Purpir;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.quiveee.purpir.common.block.CharLogProcessorBlock;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Purpir.MODID);

    public static final DeferredBlock<Block> ULTRA_PURPLE_BLOCK = BLOCKS.register("ultra_purple_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.AMETHYST)
                    .lightLevel(state -> 15)
            ));

    public static final DeferredBlock<Block> ULTRA_PURPLE_CASING = BLOCKS.register("ultra_purple_casing",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(4.0f, 8.0f)
                    .sound(SoundType.METAL)
            ));
    public static final DeferredBlock<Block> CHAR_PLANK = BLOCKS.register("char_plank",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.WOOD)
            ));
    public static final DeferredBlock<Block> CHAR_LOG = BLOCKS.register("char_log",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(3.0f, 4.0f)
                    .sound(SoundType.WOOD)
            ));

    public static final DeferredBlock<Block> CHAR_LOG_PROCESSOR = BLOCKS.register("char_log_processor",
            () -> new CharLogProcessorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(3.5F, 6.0F)
                    .sound(SoundType.METAL)));
}
