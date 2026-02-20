package com.lumiscosity.rounded.compat;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class VerdanceCompat {
    public static final BlockBehaviour.Properties TREATED_MULBERRY_PLANKS =
            BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
    ;

    public static void register() {
        register_treated_plank("compat/verdance/treated_mulberry_planks", TREATED_MULBERRY_PLANKS, "verdance", "mulberry");

    }
}
