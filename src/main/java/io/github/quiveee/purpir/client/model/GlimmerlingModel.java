package io.github.quiveee.purpir.client.model;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.common.entity.GlimmerlingEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GlimmerlingModel extends GeoModel<GlimmerlingEntity> {
    @Override
    public ResourceLocation getModelResource(GlimmerlingEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "geo/glimmerling.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(GlimmerlingEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "textures/entity/glimmerling.png");
    }

    @Override
    public ResourceLocation getAnimationResource(GlimmerlingEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "animations/glimmerling.animation.json");
    }
}
