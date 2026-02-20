package com.lumiscosity.rounded.compat;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class CharmCompat {
    public static final BlockBehaviour.Properties TREATED_EBONY_PLANKS =
            BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("charm", "ebony_planks")))
    ;

    public static final BlockBehaviour.Properties TREATED_AZALEA_PLANKS =
            BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("charm", "azalea_planks")))
    ;


    public static void register() {
        register_treated_plank("compat/charm/treated_ebony_planks", TREATED_EBONY_PLANKS, "charm", "ebony");
        register_treated_plank("compat/charm/treated_azalea_planks", TREATED_AZALEA_PLANKS, "charm", "azalea");

    }
}