package ua.lowerinternet.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;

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

        // Play a short guitar note for everyone nearby.
        level.playSound(null, player.blockPosition(), SoundEvents.NOTE_BLOCK_GUITAR.value(),
                SoundSource.PLAYERS, 1.0F, 0.85F + player.getRandom().nextFloat() * 0.3F);

        // Emit a small burst of colorful note particles around the player.
        if (level instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 8; i++) {
                double hue = player.getRandom().nextDouble();
                double angle = (Math.PI * 2.0 * i) / 8.0;
                double x = player.getX() + Math.cos(angle) * 0.8;
                double z = player.getZ() + Math.sin(angle) * 0.8;
                serverLevel.sendParticles(ParticleTypes.NOTE,
                        x, player.getY() + 1.0 + player.getRandom().nextDouble() * 0.7, z,
                        0, hue, 0.0, 0.0, 1.0);
            }
        }

        // Hit every living entity within a four-block radius around the player,
        // regardless of which direction the player is facing.
        var area = player.getBoundingBox().inflate(4.0);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area)) {
            if (target == player || target.isSpectator()) {
                continue;
            }

            if (target.distanceToSqr(player) > 16.0) {
                continue;
            }

            var direction = target.position().subtract(player.position());
            double horizontalLength = Math.sqrt(direction.x * direction.x + direction.z * direction.z);
            if (horizontalLength < 1.0E-4) {
                direction = player.getLookAngle();
                horizontalLength = Math.sqrt(direction.x * direction.x + direction.z * direction.z);
            }
            if (horizontalLength < 1.0E-4) {
                continue;
            }

            target.hurt(level.damageSources().playerAttack(player), 7.0F);
            target.knockback(1.1, -direction.x / horizontalLength, -direction.z / horizontalLength);
        }

        player.getCooldowns().addCooldown(stack, 100);
        return InteractionResult.SUCCESS;
    }
}
