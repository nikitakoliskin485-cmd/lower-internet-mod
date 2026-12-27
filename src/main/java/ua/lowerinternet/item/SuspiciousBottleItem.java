package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class SuspiciousBottleItem extends Item {
    public SuspiciousBottleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        // The consumable component supplies the drinking animation and delay.
        return super.use(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        ItemStack result = super.finishUsingItem(stack, level, user);
        if (!level.isClientSide() && user instanceof Player player) {
            switch (player.getRandom().nextInt(4)) {
                case 0 -> player.addEffect(new MobEffectInstance(MobEffects.POISON, 20 * 12, 0));
                case 1 -> player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 20 * 35, 0));
                case 2 -> player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20 * 25, 1));
                default -> player.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 20 * 18, 0));
            }
        }
        return result;
    }
}
