package ua.lowerinternet.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Blocks;
import ua.lowerinternet.ModItems;

public final class TomatoSeedsItem extends Item {
    public TomatoSeedsItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        BlockPos soilPos = context.getClickedPos();
        BlockPos cropPos = soilPos.above();

        if (!level.getBlockState(soilPos).is(Blocks.FARMLAND)
                || !level.getBlockState(cropPos).isAir()) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            level.setBlock(cropPos, ModItems.TOMATO_CROP.defaultBlockState(), 3);
            if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
        }
        return InteractionResult.SUCCESS;
    }
}
