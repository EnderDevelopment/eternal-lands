package com.epicrealms.registry;

import com.epicrealms.EpicRealms;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(EpicRealms.MOD_ID);

    public static final DeferredBlock<Block> CRYSTAL_BLOCK = REGISTER.registerBlock("crystal_block",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.AMETHYST)));

    private ModBlocks() {}
}
