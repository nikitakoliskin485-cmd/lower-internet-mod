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

/** Wearable shorts with a temporary speed and resistance bonus. */
public final class UrbanShortsItem extends Item {
    public UrbanShortsItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        ItemStack held = player.getItemInHand(hand);
        ItemStack previous = player.getItemBySlot(EquipmentSlot.LEGS).copy();
        ItemStack wearable = held.copy();
        wearable.setCount(1);
        player.setItemSlot(EquipmentSlot.LEGS, wearable);
        if (!previous.isEmpty()) player.setItemInHand(hand, previous);
        else if (!player.getAbilities().instabuild) held.shrink(1);

        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 60 * 3, 0));
        player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 60 * 3, 0));
        return InteractionResult.SUCCESS;
    }
}
