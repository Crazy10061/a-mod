package com.code.Item;

import com.code.aMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> ITEM1 = create("item1");
    public static final ResourceKey<Item> ITEM2 = create("item2");
    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, aMod.id(name));
    }
}