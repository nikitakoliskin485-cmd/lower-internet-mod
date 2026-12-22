package ua.lowerinternet;

import net.fabricmc.api.ModInitializer;
import ua.lowerinternet.item.EquipmentEffects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LowerInternetMod implements ModInitializer {
    public static final String MOD_ID = "lower_internet";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        EquipmentEffects.initialize();
        LOGGER.info("Нижній інтернет завантажено! Предмети зареєстровано.");
    }
}
