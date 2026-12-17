package io.github.quiveee.purpir.client.model;

import io.github.quiveee.purpir.Purpir;
import io.github.quiveee.purpir.common.entity.Fired_Char_Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FiredCharGeoModel extends GeoModel<Fired_Char_Entity> {
    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "geo/fired_char.geo.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "textures/entity/fired_char_texture.png");
    private static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(Purpir.MODID, "animations/fired_char.animation.json");

    @Override
    public ResourceLocation getModelResource(Fired_Char_Entity entity) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(Fired_Char_Entity entity) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(Fired_Char_Entity entity) {
        return ANIMATION;
    }
}
