package io.github.quiveee.purpir.client.model;

import io.github.quiveee.purpir.Purpir;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.model.GeoModel;

public class PurpirCreatureGeoModel<T extends Entity & GeoEntity> extends GeoModel<T> {
    private final ResourceLocation model;
    private final ResourceLocation texture;
    private final ResourceLocation animation;

    public PurpirCreatureGeoModel(String id) {
        this.model = ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "geo/" + id + ".geo.json");
        this.texture = ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "textures/entity/" + id + ".png");
        this.animation = ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "animations/" + id + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(T entity) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(T entity) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(T entity) {
        return animation;
    }
}
