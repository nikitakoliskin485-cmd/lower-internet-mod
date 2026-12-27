package ua.lowerinternet.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import ua.lowerinternet.LowerInternetMod;

public final class ModEntityTypes {
    private ModEntityTypes() {}

    public static final EntityType<ProphetSanboyEntity> PROPHET_SANBOY = register(
            "prophet_sanboy",
            EntityType.Builder.<ProphetSanboyEntity>of(ProphetSanboyEntity::new, MobCategory.CREATURE)
                    .sized(1.9F, 2.9F)
                    .eyeHeight(2.55F)
                    .clientTrackingRange(10)
    );

    public static final EntityType<NeroOffEntity> NERO_OFF = register(
            "nero_off",
            EntityType.Builder.<NeroOffEntity>of(NeroOffEntity::new, MobCategory.CREATURE)
                    .sized(1.3F, 1.8F)
                    .eyeHeight(1.55F)
                    .clientTrackingRange(8)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(
                Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, name)
        );
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(PROPHET_SANBOY, ProphetSanboyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(NERO_OFF, NeroOffEntity.createAttributes());
        LowerInternetMod.LOGGER.info("Registered Prophet Sanboy and Nero Off entities.");
    }
}
