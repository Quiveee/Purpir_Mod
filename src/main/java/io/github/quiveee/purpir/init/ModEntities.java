package io.github.quiveee.purpir.init;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.common.entity.Fired_Char_Entity; // Make sure this matches your folder!
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Purpir.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<Fired_Char_Entity>> FIRED_CHAR =
            ENTITIES.register("fired_char", () ->
                    EntityType.Builder.of(Fired_Char_Entity::new, MobCategory.MONSTER)
                            .sized(0.6F, 0.95F)
                            .build(ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "fired_char").toString())
            );

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
