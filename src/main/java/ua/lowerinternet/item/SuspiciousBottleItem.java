package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public final class SuspiciousBottleItem extends Item {
    public SuspiciousBottleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        switch (player.getRandom().nextInt(4)) {
            case 0 -> player.addEffect(new MobEffectInstance(MobEffects.POISON, 20 * 12, 0));
            case 1 -> player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 20 * 35, 0));
            case 2 -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20 * 25, 1));
            default -> player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 20 * 18, 0));
        }

        if (!player.getAbilities().instabuild) {
            player.getItemInHand(hand).shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}
