package ua.lowerinternet;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.lowerinternet.entity.ModEntityTypes;
import ua.lowerinternet.entity.ProphetSanboySpawner;
import ua.lowerinternet.sound.ProphetSanboySounds;
import ua.lowerinternet.sound.NeroOffSounds;
import ua.lowerinternet.item.EquipmentEffects;

public final class LowerInternetMod implements ModInitializer {
    public static final String MOD_ID = "lower_internet";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ProphetSanboySounds.initialize();
        NeroOffSounds.initialize();
        EquipmentEffects.initialize();
        ModEntityTypes.initialize();
        ProphetSanboySpawner.initialize();
        LOGGER.info("Нижній інтернет завантажено! Предмети та Пророка Санбоя зареєстровано.");
    }
}
