package com.lumiscosity.rounded.compat;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class GardensofthedeadCompat {
    public static final BlockBehaviour.Properties TREATED_SOULBLIGHT_PLANKS =
            BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("gardens_of_the_dead", "soulblight_planks")))
    ;

    public static final BlockBehaviour.Properties TREATED_WHISTLECANE_PLANKS =
            BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("gardens_of_the_dead", "whistlecane_planks")))
    ;


    public static void register() {
        register_treated_plank("compat/gardens_of_the_dead/treated_soulblight_planks", TREATED_SOULBLIGHT_PLANKS, "gardens_of_the_dead", "soulblight");
        register_treated_plank("compat/gardens_of_the_dead/treated_whistlecane_planks", TREATED_WHISTLECANE_PLANKS, "gardens_of_the_dead", "whistlecane");

    }
}