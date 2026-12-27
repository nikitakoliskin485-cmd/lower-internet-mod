package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Wearable glasses that enable a pink local visual filter on the client. */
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

        // Equip the glasses and safely return the previous head item to the hand.
        player.setItemSlot(EquipmentSlot.HEAD, glasses);
        if (!oldHelmet.isEmpty()) {
            player.setItemInHand(hand, oldHelmet);
        } else if (!player.getAbilities().instabuild) {
            held.shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}
