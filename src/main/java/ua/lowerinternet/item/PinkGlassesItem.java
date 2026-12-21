package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** Gives the wearer a short burst of clear vision and alertness. */
public final class PinkGlassesItem extends Item {
    public PinkGlassesItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) return InteractionResult.PASS;
        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 60 * 5, 0));
        player.getCooldowns().addCooldown(player.getItemInHand(hand), 20 * 10);
        return InteractionResult.SUCCESS;
    }
}
