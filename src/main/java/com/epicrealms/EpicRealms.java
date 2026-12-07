package com.epicrealms;

import com.epicrealms.entity.ModEntities;
import com.epicrealms.entity.ShadowWraith;
import com.epicrealms.registry.ModBlocks;
import com.epicrealms.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("epicrealms")
public class EpicRealms {
    public static final String MOD_ID = "epicrealms";

    public EpicRealms(IEventBus modEventBus) {
        DeferredRegister.create(Registries.ENTITY_TYPE, MOD_ID)
                .register(modEventBus);
        ModEntities.REGISTER.register(modEventBus);
        ModItems.REGISTER.register(modEventBus);
        ModBlocks.REGISTER.register(modEventBus);
        modEventBus.addListener(this::registerAttributes);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        AttributeSupplier.Builder builder = ShadowWraith.createAttributes();
        for (ModEntities.EntryHolder holder : ModEntities.ATTRIBUTED) {
            AttributeSupplier.Builder b = holder.attributeBuilder().get();
            event.put((EntityType<? extends Mob>) holder.type().get(), b.build());
        }
    }
}
