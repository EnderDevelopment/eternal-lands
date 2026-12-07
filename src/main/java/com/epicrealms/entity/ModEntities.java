package com.epicrealms.entity;

import com.epicrealms.EpicRealms;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister.Entities REGISTER = DeferredRegister.createEntities(EpicRealms.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<ShadowWraith>> SHADOW_WRAITH =
            REGISTER.registerEntityType("shadow_wraith", ShadowWraith::new, EntityType.Builder.of(ShadowWraith::new, net.minecraft.world.entity.MobCategory.MONSTER).sized(0.7F, 2.2F));

    public static final List<EntryHolder> ATTRIBUTED = new ArrayList<>();

    static {
        ATTRIBUTED.add(new EntryHolder(SHADOW_WRAITH, ShadowWraith::createAttributes));
    }

    public record EntryHolder(DeferredHolder<EntityType<?>, EntityType<? extends Mob>> type,
                              Supplier<AttributeSupplier.Builder> attributeBuilder) {}

    private ModEntities() {}

    static String id(String name) {
        return EpicRealms.MOD_ID + ":" + name;
    }
}
