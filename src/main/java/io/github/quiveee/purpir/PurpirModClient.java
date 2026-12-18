package io.github.quiveee.purpir;

import io.github.quiveee.purpir.init.ModEntities;
import io.github.quiveee.purpir.client.renderer.FiredCharRenderer;
import io.github.quiveee.purpir.client.renderer.PurpirCreatureRenderer;
import io.github.quiveee.purpir.client.renderer.GlimmerlingRenderer;
import io.github.quiveee.purpir.client.renderer.GloomlingRenderer;
import io.github.quiveee.purpir.menu.CharLogProcessorScreen;
import io.github.quiveee.purpir.menu.ModMenus;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Purpir.MODID, dist = Dist.CLIENT)
// Added bus = EventBusSubscriber.Bus.MOD so client-side mod events register correctly
@EventBusSubscriber(modid = Purpir.MODID, value = Dist.CLIENT)
public class PurpirModClient {
    public PurpirModClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        Purpir.LOGGER.info("HELLO FROM CLIENT SETUP");
        Purpir.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FIRED_CHAR.get(), FiredCharRenderer::new);
        event.registerEntityRenderer(ModEntities.GLIMMERLING.get(), GlimmerlingRenderer::new);
        event.registerEntityRenderer(ModEntities.GLOOMLING.get(), GloomlingRenderer::new);
    }

    @SubscribeEvent
    public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.CHAR_LOG_PROCESSOR.get(), CharLogProcessorScreen::new);
    }
}
