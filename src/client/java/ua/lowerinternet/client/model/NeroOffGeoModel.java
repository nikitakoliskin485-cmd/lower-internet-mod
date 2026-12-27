package ua.lowerinternet.client.model;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.LowerInternetMod;
import ua.lowerinternet.entity.NeroOffEntity;

/** Uses the adult and baby models supplied for Nero Off. */
public final class NeroOffGeoModel extends GeoModel<NeroOffEntity> {
    public static final DataTicket<Boolean> IS_BABY = DataTickets.create("lower_internet_nero_off_is_baby", Boolean.class);

    private static final Identifier ADULT_MODEL = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "entity/fox"
    );
    private static final Identifier BABY_MODEL = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "entity/fox_baby"
    );
    private static final Identifier ADULT_TEXTURE = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "textures/entity/fox_texture.png"
    );
    private static final Identifier BABY_TEXTURE = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "textures/entity/fox_baby_texture.png"
    );
    private static final Identifier ANIMATIONS = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "entity/fox"
    );

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Boolean.TRUE.equals(renderState.getGeckolibData(IS_BABY)) ? BABY_MODEL : ADULT_MODEL;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Boolean.TRUE.equals(renderState.getGeckolibData(IS_BABY)) ? BABY_TEXTURE : ADULT_TEXTURE;
    }

    @Override
    public Identifier getAnimationResource(NeroOffEntity animatable) {
        return ANIMATIONS;
    }
}
