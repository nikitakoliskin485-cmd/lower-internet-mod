package ua.lowerinternet;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import ua.lowerinternet.item.NeutralizingSaladItem;
import ua.lowerinternet.item.TomatoCropBlock;
import ua.lowerinternet.item.TomatoSeedsItem;
import ua.lowerinternet.item.SuspiciousBottleItem;
import ua.lowerinternet.item.DonGlassesItem;
import ua.lowerinternet.item.BlueWigItem;
import ua.lowerinternet.item.ProphetGuitarItem;
import ua.lowerinternet.item.PinkGlassesItem;
import ua.lowerinternet.item.UrbanShortsItem;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

public final class ModItems {
    private ModItems() {}

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, name)
        );
        Item item = factory.apply(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    private static Block registerCrop() {
        ResourceKey<Block> key = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, "tomato_crop")
        );
        Block block = new TomatoCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).setId(key));
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationModifier(saturation)
                .build();
    }

    private static ResourceKey<EquipmentAsset> equipmentAsset(String name) {
        return ResourceKey.create(
                EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath(LowerInternetMod.MOD_ID, name)
        );
    }

    private static final ResourceKey<EquipmentAsset> PINK_GLASSES_ASSET = equipmentAsset("pink_glasses");
    private static final ResourceKey<EquipmentAsset> URBAN_SHORTS_ASSET = equipmentAsset("urban_shorts");

    public static final Item PINK_GLASSES = register("pink_glasses", PinkGlassesItem::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).setAsset(PINK_GLASSES_ASSET).build()));
    public static final Item TOMATO = register("tomato", Item::new,
            new Item.Properties().food(food(3, 0.3f), net.minecraft.world.item.component.Consumables.defaultFood().build()));
    public static final Item TOMATO_SEEDS = register("tomato_seeds", TomatoSeedsItem::new, new Item.Properties());
    public static final Block TOMATO_CROP = registerCrop();
    public static final Item NEUTRALIZING_SALAD = register("neutralizing_salad", NeutralizingSaladItem::new,
            new Item.Properties().food(food(6, 0.6f), net.minecraft.world.item.component.Consumables.defaultFood().build()).component(DataComponents.CONSUMABLE, Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.DRINK).build()));
    public static final Item PICOLINI = register("picolini", Item::new,
            new Item.Properties().food(food(5, 0.6f), net.minecraft.world.item.component.Consumables.defaultFood().build()));
    public static final Item URBAN_SHORTS = register("urban_shorts", UrbanShortsItem::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.LEGS).setAsset(URBAN_SHORTS_ASSET).build()));
    public static final Item SUSPICIOUS_BOTTLE = register("suspicious_bottle", SuspiciousBottleItem::new,
            new Item.Properties().stacksTo(16).component(DataComponents.CONSUMABLE, Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.DRINK).build()));
    public static final Item PROPHET_GUITAR = register("prophet_guitar", ProphetGuitarItem::new,
            new Item.Properties().stacksTo(1));
    public static final Item DON_GLASSES = register("don_glasses", DonGlassesItem::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item BLUE_WIG = register("blue_wig", BlueWigItem::new, new Item.Properties().stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build()));
    public static final Item HOLSTER_BAG = register("holster_bag", BundleItem::new, new Item.Properties().stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item PROPHET_SANBOY_SPAWN_EGG = register("prophet_sanboy_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ua.lowerinternet.entity.ModEntityTypes.PROPHET_SANBOY));
    public static final Item NERO_OFF_SPAWN_EGG = register("nero_off_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ua.lowerinternet.entity.ModEntityTypes.NERO_OFF));

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(TOMATO);
            entries.accept(TOMATO_SEEDS);
            entries.accept(SUSPICIOUS_BOTTLE);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
            entries.accept(NEUTRALIZING_SALAD);
            entries.accept(PICOLINI);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(PINK_GLASSES);
            entries.accept(URBAN_SHORTS);
            entries.accept(PROPHET_GUITAR);
            entries.accept(DON_GLASSES);
            entries.accept(BLUE_WIG);
            entries.accept(HOLSTER_BAG);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(PROPHET_SANBOY_SPAWN_EGG);
            entries.accept(NERO_OFF_SPAWN_EGG);
        });
    }

    public static ItemStack stack(Item item) {
        return new ItemStack(item);
    }
}
