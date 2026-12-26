package ua.lowerinternet.client.model;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.LowerInternetMod;

public final class ModEntityModelLayers {
    public static final ModelLayerLocation PROPHET_SANBOY = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, "prophet_sanboy"),
            "main"
    );

    private ModEntityModelLayers() {}

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(PROPHET_SANBOY, ProphetSanboyModel::createBodyLayer);
    }
}
