package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Wearable glasses that grant night vision while being put on. */
public final class PinkGlassesItem extends Item {
    public PinkGlassesItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        ItemStack held = player.getItemInHand(hand);
        ItemStack oldHelmet = player.getItemBySlot(EquipmentSlot.HEAD).copy();
        ItemStack glasses = held.copy();
        glasses.setCount(1);

        // Put the glasses on and return the previous helmet to the player's hand.
        player.setItemSlot(EquipmentSlot.HEAD, glasses);
        if (!oldHelmet.isEmpty()) {
            player.setItemInHand(hand, oldHelmet);
        } else if (!player.getAbilities().instabuild) {
            held.shrink(1);
        }

        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 60 * 5, 0));
        return InteractionResult.SUCCESS;
    }
}
