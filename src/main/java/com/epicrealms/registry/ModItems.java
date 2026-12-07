package com.epicrealms.registry;

import com.epicrealms.EpicRealms;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(EpicRealms.MOD_ID);

    public static final DeferredItem<Item> WRAITH_ESSENCE = REGISTER.registerSimpleItem("wraith_essence");

    private ModItems() {}
}
