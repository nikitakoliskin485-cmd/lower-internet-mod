package ua.lowerinternet.client.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.LowerInternetMod;
import ua.lowerinternet.client.model.ModEntityModelLayers;
import ua.lowerinternet.client.model.ProphetSanboyModel;
import ua.lowerinternet.client.state.ProphetSanboyRenderState;
import ua.lowerinternet.entity.ProphetSanboyEntity;

public final class ProphetSanboyRenderer extends MobRenderer<
        ProphetSanboyEntity,
        ProphetSanboyRenderState,
        ProphetSanboyModel
> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID,
            "textures/entity/prophet_sanboy.png"
    );

    public ProphetSanboyRenderer(EntityRendererProvider.Context context) {
        super(context,
                new ProphetSanboyModel(context.bakeLayer(ModEntityModelLayers.PROPHET_SANBOY)),
                1.0F);
    }

    @Override
    public ProphetSanboyRenderState createRenderState() {
        return new ProphetSanboyRenderState();
    }

    @Override
    public Identifier getTextureLocation(ProphetSanboyRenderState state) {
        return TEXTURE;
    }
}
