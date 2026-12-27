package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class BlueWigItem extends Item {
    public BlueWigItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        equip(player, hand, EquipmentSlot.HEAD);
        return InteractionResult.SUCCESS;
    }

    private static void equip(Player player, InteractionHand hand, EquipmentSlot slot) {
        ItemStack held = player.getItemInHand(hand);
        ItemStack previous = player.getItemBySlot(slot).copy();
        ItemStack wearable = held.copy();
        wearable.setCount(1);
        player.setItemSlot(slot, wearable);
        if (!previous.isEmpty()) player.setItemInHand(hand, previous);
        else if (!player.getAbilities().instabuild) held.shrink(1);
    }
}
