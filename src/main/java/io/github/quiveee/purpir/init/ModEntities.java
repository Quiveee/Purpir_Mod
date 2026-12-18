package io.github.quiveee.purpir.init;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.common.entity.Fired_Char_Entity; // Make sure this matches your folder!
import io.github.quiveee.purpir.common.entity.GlimmerlingEntity;
import io.github.quiveee.purpir.common.entity.GloomlingEntity;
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

    public static final DeferredHolder<EntityType<?>, EntityType<GlimmerlingEntity>> GLIMMERLING =
            ENTITIES.register("glimmerling", () -> EntityType.Builder.of(GlimmerlingEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F)
                    .build(ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "glimmerling").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<GloomlingEntity>> GLOOMLING =
            ENTITIES.register("gloomling", () -> EntityType.Builder.of(GloomlingEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .build(ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "gloomling").toString()));

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
