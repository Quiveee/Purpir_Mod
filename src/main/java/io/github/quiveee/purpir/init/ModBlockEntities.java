package io.github.quiveee.purpir.init;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.common.block.CharLogProcessorBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Purpir.MODID);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CharLogProcessorBlockEntity>> CHAR_LOG_PROCESSOR =
            TYPES.register("char_log_processor", () -> BlockEntityType.Builder.of(CharLogProcessorBlockEntity::new,
                    ModBlocks.CHAR_LOG_PROCESSOR.get()).build(null));
}
