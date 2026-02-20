package com.lumiscosity.rounded.compat;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class PearfectionCompat {
    public static final BlockBehaviour.Properties TREATED_CALLERY_PLANKS =
            BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("pearfection", "callery_planks")))
    ;

    public static void register() {
        register_treated_plank("compat/pearfection/treated_callery_planks", TREATED_CALLERY_PLANKS, "pearfection", "callery");

    }
}