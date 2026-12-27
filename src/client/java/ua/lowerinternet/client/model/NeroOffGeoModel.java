package ua.lowerinternet.client.model;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.LowerInternetMod;
import ua.lowerinternet.entity.NeroOffEntity;

/** References the user's original Blockbench geometry and animation JSON files. */
public final class NeroOffGeoModel extends GeoModel<NeroOffEntity> {
    private static final Identifier MODEL = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "entity/fox"
    );
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "textures/entity/fox_texture.png"
    );
    private static final Identifier ANIMATIONS = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "entity/fox"
    );

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return MODEL;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return TEXTURE;
    }

    @Override
    public Identifier getAnimationResource(NeroOffEntity animatable) {
        return ANIMATIONS;
    }
}
