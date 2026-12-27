package ua.lowerinternet.item;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.server.level.ServerPlayer;
import ua.lowerinternet.ModItems;

/**
 * Keeps equipment bonuses active only while their granting item is worn.
 * Player scoreboard tags remember which effects are managed by this mod.
 */
public final class EquipmentEffects {
    private static final String SPEED_TAG = "lower_internet_equipment_speed";
    private static final String JUMP_TAG = "lower_internet_equipment_jump";
    private static final String RESISTANCE_TAG = "lower_internet_equipment_resistance";
    private static final String NIGHT_VISION_TAG = "lower_internet_equipment_night_vision";

    private EquipmentEffects() {}

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                boolean wearingWig = player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.BLUE_WIG);
                boolean wearingDonGlasses = player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.DON_GLASSES);
                boolean wearingShorts = player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.URBAN_SHORTS);

                // Both the wig and shorts grant speed, so speed remains while either is worn.
                sync(player, wearingWig || wearingShorts, SPEED_TAG, MobEffects.SPEED);
                sync(player, wearingWig, JUMP_TAG, MobEffects.JUMP_BOOST);
                sync(player, wearingShorts, RESISTANCE_TAG, MobEffects.RESISTANCE);
                sync(player, wearingDonGlasses, NIGHT_VISION_TAG, MobEffects.NIGHT_VISION);
            }
        });
    }

    private static void sync(ServerPlayer player, boolean shouldBeActive, String tag,
                             Holder<MobEffect> effect) {
        boolean managed = player.entityTags().contains(tag);

        if (shouldBeActive) {
            if (!managed) {
                player.addTag(tag);
            }
            if (!player.hasEffect(effect)) {
                player.addEffect(new MobEffectInstance(effect, Integer.MAX_VALUE, 0, false, false, true));
            }
        } else if (managed) {
            player.removeEffect(effect);
            player.removeTag(tag);
        }
    }
}
