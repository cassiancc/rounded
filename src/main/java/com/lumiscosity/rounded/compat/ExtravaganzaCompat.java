package com.lumiscosity.rounded.compat;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class ExtravaganzaCompat {
    public static final BlockBehaviour.Properties TREATED_HEVEA_BRASILIENSIS_PLANKS =
            BlockBehaviour.Properties.of().strength(2.0f).sound(SoundType.WOOD).ignitedByLava().instrument(NoteBlockInstrument.BASS)
    ;

    public static void register() {
        register_treated_plank("compat/treated_hevea_brasiliensis_planks", TREATED_HEVEA_BRASILIENSIS_PLANKS, "extravaganza", "hevea_brasiliensis");

    }
}
