package ua.lowerinternet.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import ua.lowerinternet.LowerInternetMod;

/** Sound events used by Prophet Sanboy. */
public final class ProphetSanboySounds {
    private ProphetSanboySounds() {}

    public static final SoundEvent AMBIENT = register("entity.prophet_sanboy.ambient");
    public static final SoundEvent HURT = register("entity.prophet_sanboy.hurt");
    public static final SoundEvent DEATH = register("entity.prophet_sanboy.death");
    public static final SoundEvent TRADE = register("entity.prophet_sanboy.trade");
    public static final SoundEvent FAILED_TRADE = register("entity.prophet_sanboy.trade_failed");

    private static SoundEvent register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, path);
        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }

    public static void initialize() {
        LowerInternetMod.LOGGER.info("Registered Prophet Sanboy ambient, hurt and death sounds.");
    }
}
