package ua.lowerinternet.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class ProphetGuitarItem extends Item {
    public ProphetGuitarItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.FAIL;
        }

        var area = player.getBoundingBox().inflate(5.0, 2.0, 5.0);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area)) {
            if (target == player || !player.hasLineOfSight(target)) {
                continue;
            }

            var direction = target.position().subtract(player.position()).normalize();
            if (direction.dot(player.getLookAngle()) > 0.35) {
                target.hurt(level.damageSources().playerAttack(player), 7.0F);
                target.knockback(1.1, -direction.x, -direction.z);
            }
        }

        player.getCooldowns().addCooldown(stack, 100);
        return InteractionResult.SUCCESS;
    }
}
