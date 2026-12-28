package com.code.Item;

import com.code.food.ModFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;


import java.util.function.Function;

public class ModItems {

    public static final Item ITEM1 = register(
            ModItemIds.ITEM1,
            Item::new,
            new Item.Properties()
    );
    public static final Item ITEM2 = register(
            ModItemIds.ITEM2,
            Item::new,
            new Item.Properties()
    );
    public static final Item ITEM3 = register(
            ModItemIds.ITEM3,
            Item::new,
            new Item.Properties()
    );
    public static final Item ITEM4 = register(
            ModItemIds.ITEM4,
            Item::new,
            new Item.Properties()
    );
    public static final Item DOOHICKEY = register(
            ModItemIds.DOOHICKEY,
            Item::new,
            new Item.Properties()
    );
    public static final Item WHATCHAMACALLIT = register(
            ModItemIds.WHATCHAMACALLIT,
            Item::new,
            new Item.Properties().food(ModFoods.WHATCHAMACALLIT, ModFoods.WHATCHAMACALLIT_CONSUMABLE_COMPONENT)
    );
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize() {
        // Get the event for modifying entries in the ingredients group.
// And register an event handler that adds our suspicious item to the ingredients group.
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab.accept(ModItems.ITEM1));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab.accept(ModItems.ITEM2));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab.accept(ModItems.ITEM3));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab.accept(ModItems.ITEM4));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab.accept(ModItems.DOOHICKEY));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(ModItems.WHATCHAMACALLIT));
    }

}