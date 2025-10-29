package com.lumiscosity.rounded.compat;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

public class CharmCompat {
    public static final AbstractBlock.Settings TREATED_EBONY_PLANKS =
            Block.Settings.copy(Registries.BLOCK.get(Identifier.of("charm", "ebony_planks")))
    ;

    public static final AbstractBlock.Settings TREATED_AZALEA_PLANKS =
            Block.Settings.copy(Registries.BLOCK.get(Identifier.of("charm", "azalea_planks")))
    ;


    public static void register() {
        register_treated_plank("compat/charm/treated_ebony_planks", TREATED_EBONY_PLANKS, "charm", "ebony");
        register_treated_plank("compat/charm/treated_azalea_planks", TREATED_AZALEA_PLANKS, "charm", "azalea");

    }
}