package ua.lowerinternet.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.CropBlock;
import ua.lowerinternet.ModItems;

public final class TomatoCropBlock extends CropBlock {
    public TomatoCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Item getBaseSeedId() {
        return ModItems.TOMATO_SEEDS;
    }
}
