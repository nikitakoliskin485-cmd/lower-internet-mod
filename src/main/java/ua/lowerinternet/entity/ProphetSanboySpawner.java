package ua.lowerinternet.entity;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.Heightmap;
import ua.lowerinternet.LowerInternetMod;

/** Spawns one persistent Sanboy near an inhabited village every so often. */
public final class ProphetSanboySpawner {
    private static final long SPAWN_INTERVAL_TICKS = 1200L;
    private static final int SEARCH_ATTEMPTS = 32;

    private ProphetSanboySpawner() {}

    public static void initialize() {
        ServerTickEvents.END_LEVEL_TICK.register(ProphetSanboySpawner::trySpawnNearVillage);
    }

    private static void trySpawnNearVillage(ServerLevel level) {
        if (level.getGameTime() % SPAWN_INTERVAL_TICKS != 0L) {
            return;
        }

        for (ServerPlayer player : level.players()) {
            if (player.isSpectator() || !level.isVillage(player.blockPosition())) {
                continue;
            }

            if (!level.getEntitiesOfClass(
                    ProphetSanboyEntity.class,
                    player.getBoundingBox().inflate(96.0D)
            ).isEmpty()) {
                continue;
            }

            for (int attempt = 0; attempt < SEARCH_ATTEMPTS; attempt++) {
                int x = player.blockPosition().getX() + player.getRandom().nextInt(49) - 24;
                int z = player.blockPosition().getZ() + player.getRandom().nextInt(49) - 24;
                BlockPos surface = level.getHeightmapPos(
                        Heightmap.Types.MOTION_BLOCKING,
                        new BlockPos(x, player.blockPosition().getY(), z)
                );

                if (!level.isVillage(surface)
                        || !level.getBlockState(surface.below()).isSolidRender()
                        || !level.getBlockState(surface).isAir()
                        || !level.getBlockState(surface.above()).isAir()
                        || !level.getBlockState(surface.above(2)).isAir()) {
                    continue;
                }

                ProphetSanboyEntity sanboy = new ProphetSanboyEntity(ModEntityTypes.PROPHET_SANBOY, level);
                sanboy.setPos(surface.getX() + 0.5D, surface.getY(), surface.getZ() + 0.5D);
                sanboy.setYRot(player.getYRot());
                sanboy.setYHeadRot(player.getYRot());
                sanboy.setXRot(0.0F);

                if (level.noCollision(sanboy) && level.addFreshEntity(sanboy)) {
                    LowerInternetMod.LOGGER.info("Spawned Prophet Sanboy in village at {}", surface);
                    return;
                }
            }
        }
    }
}
