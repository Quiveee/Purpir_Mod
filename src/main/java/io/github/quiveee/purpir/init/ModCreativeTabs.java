package io.github.quiveee.purpir.init;

import io.github.quiveee.purpir.Purpir;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Purpir.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PURPIR_TAB = CREATIVE_MODE_TABS.register("purpir_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.purpir.purpir_tab"))
            .icon(() -> ModItems.ULTRA_PURPLE_MATTER.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                // Blocks
                output.accept(ModBlocks.ULTRA_PURPLE_BLOCK.get());
                output.accept(ModBlocks.ULTRA_PURPLE_CASING.get());
                output.accept(ModBlocks.CHAR_PLANK.get());
                output.accept(ModBlocks.CHAR_LOG.get());
                output.accept(ModBlocks.CHAR_LOG_PROCESSOR.get());

                //Items
                output.accept(ModItems.ULTRA_PURPLE_MATTER.get());
                output.accept(ModItems.SUPREME_PURPLE_MATTER.get());
                output.accept(ModItems.HARDENED_PURPLE_MATTER.get());
                output.accept(ModItems.PURPLE_MATTER.get());
                output.accept(ModItems.UNSTABLE_SOUL.get());
                output.accept(ModItems.LUCIUS_SOUL.get());
                output.accept(ModItems.KRATIC_SOUL.get());
                output.accept(ModItems.PYRE_SOUL.get());
                output.accept(ModItems.COMPRESSED_BLUE_AURORA.get());
                output.accept(ModItems.COMPRESSED_PURPLE_AURORA.get());
            })
            .build()
    );
}
