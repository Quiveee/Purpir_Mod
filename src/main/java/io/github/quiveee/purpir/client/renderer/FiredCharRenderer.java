package io.github.quiveee.purpir.client.renderer;

import io.github.quivee.purpir.Purpir;
import io.github.quivee.purpir.client.model.FiredCharModel; //Blockbench model class
import io.github.quivee.purpir.common.entity.FiredCharEntity; //entity class
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FiredCharRenderer extends MobRenderer<FiredCharEntity, FiredCharModel<FiredCharEntity>> {

    public FiredCharRenderer(EntityRendererProvider.Context context) {
        super(context, new FiredCharModel(context.bakeLayer(FiredCharModel.LAYER_LOCATION)), 0.5F); // 0.5F is shadow radius
    }

    @Override
    public ResourceLocation getTextureLocation(FiredCharEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "textures/entity/fired_char.png");
    }
}