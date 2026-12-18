package io.github.quiveee.purpir;

import com.mojang.logging.LogUtils;
import io.github.quiveee.purpir.datagen.DataGenerators; // <-- 1. Added this import
import io.github.quiveee.purpir.init.ModBlocks;
import io.github.quiveee.purpir.init.ModCreativeTabs;
import io.github.quiveee.purpir.init.ModEntities;
import io.github.quiveee.purpir.init.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(Purpir.MODID)
public class Purpir {
    public static final String MODID = "purpir";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Purpir(IEventBus modEventBus, ModContainer modContainer) {
        // Direct individual deferred registries to attach to the mod event bus
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus); // <-- Add this for entities

        // Data generation and entity attributes
        modEventBus.addListener(DataGenerators::gatherData);
        modEventBus.addListener(this::registerAttributes);
    }
    private void registerAttributes(net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(io.github.quiveee.purpir.init.ModEntities.FIRED_CHAR.get(),
                io.github.quiveee.purpir.common.entity.Fired_Char_Entity.createAttributes().build());
        event.put(io.github.quiveee.purpir.init.ModEntities.GLIMMERLING.get(),
                io.github.quiveee.purpir.common.entity.GlimmerlingEntity.createAttributes().build());
        event.put(io.github.quiveee.purpir.init.ModEntities.GLOOMLING.get(),
                io.github.quiveee.purpir.common.entity.GloomlingEntity.createAttributes().build());
    }
}
