package io.github.quiveee.purpir;

import com.mojang.logging.LogUtils;
import io.github.quiveee.purpir.datagen.DataGenerators; // <-- 1. Added this import
import io.github.quiveee.purpir.init.ModBlocks;
import io.github.quiveee.purpir.init.ModCreativeTabs;
import io.github.quiveee.purpir.init.ModEntities;
import io.github.quiveee.purpir.init.ModItems;
import io.github.quiveee.purpir.init.ModBlockEntities;
import io.github.quiveee.purpir.menu.ModMenus;
import io.github.quiveee.purpir.common.block.CharLogProcessorBlockEntity;
import mekanism.common.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.entity.monster.Monster;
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
        ModBlockEntities.TYPES.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);

        // Data generation and entity attributes
        modEventBus.addListener(DataGenerators::gatherData);
        modEventBus.addListener(this::registerAttributes);
        modEventBus.addListener(this::registerCapabilities);
        modEventBus.addListener(this::registerSpawnPlacements);
    }
    private void registerAttributes(net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(io.github.quiveee.purpir.init.ModEntities.FIRED_CHAR.get(),
                io.github.quiveee.purpir.common.entity.Fired_Char_Entity.createAttributes().build());
        event.put(io.github.quiveee.purpir.init.ModEntities.GLIMMERLING.get(),
                io.github.quiveee.purpir.common.entity.GlimmerlingEntity.createAttributes().build());
        event.put(io.github.quiveee.purpir.init.ModEntities.GLOOMLING.get(),
                io.github.quiveee.purpir.common.entity.GloomlingEntity.createAttributes().build());
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.HEAT, ModBlockEntities.CHAR_LOG_PROCESSOR.get(), (machine, side) -> machine);
        event.registerBlockEntity(net.neoforged.neoforge.capabilities.Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.CHAR_LOG_PROCESSOR.get(), (machine, side) -> new InvWrapper((net.minecraft.world.Container) machine.getItems()));
    }

    private void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.GLIMMERLING.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, reason, pos, random) -> level.getLevel().getDayTime() % 24000L < 12000L
                        && (level.getBiome(pos).is(Biomes.PLAINS) || level.getBiome(pos).is(Biomes.SUNFLOWER_PLAINS))
                        && level.getBrightness(LightLayer.SKY, pos) >= 7
                        && level.getBlockState(pos.below()).isSolidRender(level, pos.below()),
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ModEntities.GLOOMLING.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, reason, pos, random) -> {
                    long time = level.getLevel().getDayTime() % 24000L;
                    return time >= 13000L && time <= 23000L && level.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                            && level.getBrightness(LightLayer.BLOCK, pos) < 8
                            && level.getBlockState(pos.below()).isSolidRender(level, pos.below());
                }, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
