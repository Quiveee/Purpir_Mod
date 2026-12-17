package io.github.quiveee.purpir.client.renderer;

import io.github.quiveee.purpir.client.model.FiredCharGeoModel;
import io.github.quiveee.purpir.common.entity.Fired_Char_Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FiredCharRenderer extends GeoEntityRenderer<Fired_Char_Entity> {
    public FiredCharRenderer(EntityRendererProvider.Context context) {
        super(context, new FiredCharGeoModel());
        this.shadowRadius = 0.5F;
    }
}
