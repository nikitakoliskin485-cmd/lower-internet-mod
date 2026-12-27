package ua.lowerinternet.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.LowerInternetMod;
import ua.lowerinternet.client.model.NeroOffModel;
import ua.lowerinternet.client.state.NeroOffRenderState;
import ua.lowerinternet.entity.NeroOffEntity;

public final class NeroOffRenderer extends MobRenderer<NeroOffEntity, NeroOffRenderState, NeroOffModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            LowerInternetMod.MOD_ID, "textures/entity/nero_off.png"
    );

    public NeroOffRenderer(EntityRendererProvider.Context context) {
        super(context, new NeroOffModel(), 0.55F);
    }

    @Override
    public NeroOffRenderState createRenderState() {
        return new NeroOffRenderState();
    }

    @Override
    protected void scale(NeroOffRenderState state, PoseStack poseStack) {
        // The supplied Blockbench model is 39.5 model units tall; scale it to player height.
        poseStack.scale(0.7291F, 0.7291F, 0.7291F);
    }

    @Override
    public Identifier getTextureLocation(NeroOffRenderState state) {
        return TEXTURE;
    }
}
