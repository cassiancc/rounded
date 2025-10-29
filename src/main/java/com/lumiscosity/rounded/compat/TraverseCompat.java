package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class TraverseCompat {
                public static final AbstractBlock.Settings TREATED_FIR_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

               public static void register() {        register_treated_plank("compat/traverse/treated_fir_planks", TREATED_FIR_PLANKS, "traverse", "fir");

        }
    }