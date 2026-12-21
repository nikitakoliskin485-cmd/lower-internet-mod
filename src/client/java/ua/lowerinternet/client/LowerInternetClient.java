package ua.lowerinternet.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import ua.lowerinternet.ModItems;

/** Applies a translucent pink tint only to the local player's view while wearing pink glasses. */
public final class LowerInternetClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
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
