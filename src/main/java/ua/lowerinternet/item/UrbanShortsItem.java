package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** A quick-use sporty boost inspired by the urban shorts. */
public final class UrbanShortsItem extends Item {
    public UrbanShortsItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) return InteractionResult.PASS;
        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 60 * 3, 0));
        player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 60 * 3, 0));
        player.getCooldowns().addCooldown(player.getItemInHand(hand), 20 * 30);
        return InteractionResult.SUCCESS;
    }
}
