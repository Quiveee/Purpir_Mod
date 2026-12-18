package io.github.quiveee.purpir.client.renderer;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.common.entity.GloomlingEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Temporary vanilla zombie-shaped renderer until the custom Gloomling assets are ready. */
public class GloomlingRenderer extends MobRenderer<GloomlingEntity, HumanoidModel<GloomlingEntity>> {
    private static final ResourceLocation ZOMBIE_TEXTURE =
            ResourceLocation.withDefaultNamespace("textures/entity/zombie/zombie.png");

    public GloomlingRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(GloomlingEntity entity) {
        return ZOMBIE_TEXTURE;
    }
}
