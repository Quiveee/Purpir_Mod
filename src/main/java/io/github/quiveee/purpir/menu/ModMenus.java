package io.github.quiveee.purpir.menu;

import io.github.quiveee.purpir.Purpir;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Purpir.MODID);
    public static final DeferredHolder<MenuType<?>, MenuType<CharLogProcessorMenu>> CHAR_LOG_PROCESSOR = MENUS.register(
            "char_log_processor", () -> IMenuTypeExtension.create(CharLogProcessorMenu::new));

    private ModMenus() {}
}
