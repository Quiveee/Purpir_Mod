package io.github.quiveee.purpir.client.renderer;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import io.github.quiveee.purpir.client.model.PurpirCreatureGeoModel;

public class PurpirCreatureRenderer<T extends Entity & GeoEntity> extends GeoEntityRenderer<T> {
    public PurpirCreatureRenderer(EntityRendererProvider.Context context, String id, float shadowRadius) {
        super(context, new PurpirCreatureGeoModel<>(id));
        this.shadowRadius = shadowRadius;
    }
}
