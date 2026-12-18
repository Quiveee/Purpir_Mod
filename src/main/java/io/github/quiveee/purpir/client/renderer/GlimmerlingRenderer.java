package io.github.quiveee.purpir.client.renderer;

import io.github.quiveee.purpir.client.model.GlimmerlingModel;
import io.github.quiveee.purpir.common.entity.GlimmerlingEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class GlimmerlingRenderer extends GeoEntityRenderer<GlimmerlingEntity> {
    public GlimmerlingRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new GlimmerlingModel());
        this.shadowRadius = 0.25F;
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
