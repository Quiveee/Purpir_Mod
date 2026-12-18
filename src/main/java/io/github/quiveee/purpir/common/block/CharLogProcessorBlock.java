package io.github.quiveee.purpir.common.block;

import io.github.quiveee.purpir.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.server.level.ServerLevel;

public class CharLogProcessorBlock extends BaseEntityBlock {
    public static final MapCodec<CharLogProcessorBlock> CODEC = simpleCodec(CharLogProcessorBlock::new);

    public CharLogProcessorBlock(Properties properties) { super(properties); }

    @Override public MapCodec<? extends BaseEntityBlock> codec() { return CODEC; }

    @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CharLogProcessorBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null : (tickLevel, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof CharLogProcessorBlockEntity processor) {
                CharLogProcessorBlockEntity.serverTick(tickLevel, pos, blockState, processor);
            }
        };
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.is(newState.getBlock())) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof CharLogProcessorBlockEntity processor) {
                net.minecraft.world.Containers.dropContents(level, pos, processor.getItems());
            }
            super.onRemove(state, level, pos, newState, moved);
        }
    }
}
