package ua.lowerinternet.client.renderer;
import com.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import ua.lowerinternet.client.model.ProphetSanboyGeoModel;
import ua.lowerinternet.client.state.ProphetSanboyRenderState;
import ua.lowerinternet.entity.ProphetSanboyEntity;
public final class ProphetSanboyRenderer extends GeoEntityRenderer<ProphetSanboyEntity,ProphetSanboyRenderState>{
 public ProphetSanboyRenderer(EntityRendererProvider.Context context){super(context,new ProphetSanboyGeoModel());this.withScale(1.13F);}
}