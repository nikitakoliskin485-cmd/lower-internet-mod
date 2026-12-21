package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public final class NeutralizingSaladItem extends Item {
    public NeutralizingSaladItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        // Clear every active status effect and restore 3 health points.
        player.removeAllEffects();
        player.heal(3.0F);

        // Consume one salad outside of Creative mode.
        if (!player.getAbilities().instabuild) {
            player.getItemInHand(hand).shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}
