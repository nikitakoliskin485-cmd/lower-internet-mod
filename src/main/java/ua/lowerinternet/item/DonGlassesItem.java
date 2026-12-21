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

public final class DonGlassesItem extends Item {
    public DonGlassesItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        ItemStack held = player.getItemInHand(hand);
        ItemStack previous = player.getItemBySlot(EquipmentSlot.HEAD).copy();
        ItemStack wearable = held.copy();
        wearable.setCount(1);
        player.setItemSlot(EquipmentSlot.HEAD, wearable);
        if (!previous.isEmpty()) player.setItemInHand(hand, previous);
        else if (!player.getAbilities().instabuild) held.shrink(1);

        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, Integer.MAX_VALUE, 0, false, false, true));
        return InteractionResult.SUCCESS;
    }
}
