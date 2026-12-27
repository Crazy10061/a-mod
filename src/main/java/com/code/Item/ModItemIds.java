package com.code.Item;

import com.code.aMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> ITEM1 = create("item1");
    public static final ResourceKey<Item> ITEM2 = create("item2");
    public static final ResourceKey<Item> ITEM3 = create("item3");
    public static final ResourceKey<Item> ITEM4 = create("item4");
    public static final ResourceKey<Item> DOOHICKEY = create("doohickey");
    public static final ResourceKey<Item> WHATCHAMACALLIT = create("whatchamacallit");
    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, aMod.id(name));
    }
}