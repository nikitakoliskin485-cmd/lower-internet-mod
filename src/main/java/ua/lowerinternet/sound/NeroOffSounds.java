package ua.lowerinternet.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import ua.lowerinternet.LowerInternetMod;

/** Sound events used by Nero Off. */
public final class NeroOffSounds {
    private NeroOffSounds() {}

    public static final SoundEvent AMBIENT = register("entity.nero_off.ambient");
    public static final SoundEvent HURT = register("entity.nero_off.hurt");
    public static final SoundEvent DEATH = register("entity.nero_off.death");

    private static SoundEvent register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void initialize() {
        LowerInternetMod.LOGGER.info("Registered Nero Off ambient, hurt and death sounds.");
    }
}
