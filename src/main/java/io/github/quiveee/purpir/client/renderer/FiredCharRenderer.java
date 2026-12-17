package io.github.quiveee.purpir.client.renderer;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.client.model.FiredCharModel;
import io.github.quiveee.purpir.common.entity.Fired_Char_Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FiredCharRenderer extends MobRenderer<Fired_Char_Entity, FiredCharModel<Fired_Char_Entity>> {

    public FiredCharRenderer(EntityRendererProvider.Context context) {
        super(context, new FiredCharModel(context.bakeLayer(FiredCharModel.LAYER_LOCATION)), 0.5F); // 0.5F is shadow radius
    }

    @Override
    public ResourceLocation getTextureLocation(Fired_Char_Entity entity) {
        return ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "textures/entity/fired_char.png");
    }
}
