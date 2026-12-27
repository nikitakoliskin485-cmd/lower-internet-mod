package ua.lowerinternet.client.renderer;

import com.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import ua.lowerinternet.client.model.NeroOffGeoModel;
import ua.lowerinternet.client.state.NeroOffRenderState;
import ua.lowerinternet.entity.NeroOffEntity;

public final class NeroOffRenderer extends GeoEntityRenderer<NeroOffEntity, NeroOffRenderState> {
    public NeroOffRenderer(EntityRendererProvider.Context context) {
        super(context, new NeroOffGeoModel());
        // The source geometry is 39.5 model units high; scale it to about player height.
        this.withScale(0.7291F);
    }
}
