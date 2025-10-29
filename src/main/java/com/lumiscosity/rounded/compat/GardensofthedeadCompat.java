package com.lumiscosity.rounded.compat;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

public class GardensofthedeadCompat {
    public static final AbstractBlock.Settings TREATED_SOULBLIGHT_PLANKS =
            Block.Settings.copy(Registries.BLOCK.get(Identifier.of("gardens_of_the_dead", "soulblight_planks")))
    ;

    public static final AbstractBlock.Settings TREATED_WHISTLECANE_PLANKS =
            Block.Settings.copy(Registries.BLOCK.get(Identifier.of("gardens_of_the_dead", "whistlecane_planks")))
    ;


    public static void register() {
        register_treated_plank("compat/gardens_of_the_dead/treated_soulblight_planks", TREATED_SOULBLIGHT_PLANKS, "gardens_of_the_dead", "soulblight");
        register_treated_plank("compat/gardens_of_the_dead/treated_whistlecane_planks", TREATED_WHISTLECANE_PLANKS, "gardens_of_the_dead", "whistlecane");

    }
}