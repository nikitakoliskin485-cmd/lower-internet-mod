package ua.lowerinternet.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.ModItems;
import ua.lowerinternet.client.model.ModEntityModelLayers;
import ua.lowerinternet.client.renderer.NeroOffRenderer;
import ua.lowerinternet.client.renderer.ProphetSanboyRenderer;
import ua.lowerinternet.entity.ModEntityTypes;

public final class LowerInternetClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModEntityModelLayers.registerModelLayers();
        EntityRenderers.register(ModEntityTypes.PROPHET_SANBOY, ProphetSanboyRenderer::new);
        EntityRenderers.register(ModEntityTypes.NERO_OFF, NeroOffRenderer::new);

        HudElementRegistry.addFirst(
                Identifier.fromNamespaceAndPath("lower_internet", "pink_lens"),
                (graphics, deltaTracker) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    if (minecraft.player == null || minecraft.level == null) {
                        return;
                    }

                    if (minecraft.player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD)
                            .is(ModItems.PINK_GLASSES)) {
                        graphics.fill(0, 0, graphics.guiWidth(), graphics.guiHeight(), 0x99FF35D0);
                    }
                }
        );
    }
}
