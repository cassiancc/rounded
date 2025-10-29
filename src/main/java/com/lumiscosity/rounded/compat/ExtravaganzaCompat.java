package com.lumiscosity.rounded.compat;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.sound.BlockSoundGroup;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

public class ExtravaganzaCompat {
    public static final AbstractBlock.Settings TREATED_HEVEA_BRASILIENSIS_PLANKS =
            AbstractBlock.Settings.create().strength(2.0f).sounds(BlockSoundGroup.WOOD).burnable().instrument(NoteBlockInstrument.BASS)
    ;

    public static void register() {
        register_treated_plank("compat/treated_hevea_brasiliensis_planks", TREATED_HEVEA_BRASILIENSIS_PLANKS, "extravaganza", "hevea_brasiliensis");

    }
}
