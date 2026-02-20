package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class TraverseCompat {
                public static final BlockBehaviour.Properties TREATED_FIR_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

               public static void register() {        register_treated_plank("compat/traverse/treated_fir_planks", TREATED_FIR_PLANKS, "traverse", "fir");

        }
    }