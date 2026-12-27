package ua.lowerinternet.client.model;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.LowerInternetMod;
import ua.lowerinternet.entity.ProphetSanboyEntity;
public final class ProphetSanboyGeoModel extends GeoModel<ProphetSanboyEntity> {
 private static final Identifier MODEL=Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID,"entity/sanboy");
 private static final Identifier TEXTURE=Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID,"textures/entity/prophet_sanboy.png");
 private static final Identifier ANIMATIONS=Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID,"entity/sanboy");
 @Override public Identifier getModelResource(GeoRenderState state){return MODEL;}
 @Override public Identifier getTextureResource(GeoRenderState state){return TEXTURE;}
 @Override public Identifier getAnimationResource(ProphetSanboyEntity entity){return ANIMATIONS;}
}