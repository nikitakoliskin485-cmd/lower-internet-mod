package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public final class DonGlassesItem extends Item {
    public DonGlassesItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        // 12 hours of in-game night vision; using the glasses again refreshes it.
        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 60 * 60 * 12, 0, false, false, true));
        return InteractionResult.SUCCESS;
    }
}
