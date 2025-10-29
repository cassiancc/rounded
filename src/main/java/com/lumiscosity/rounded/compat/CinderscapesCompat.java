package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class CinderscapesCompat {
                public static final AbstractBlock.Settings TREATED_SCORCHED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("cinderscapes", "scorched_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_UMBRAL_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("cinderscapes", "umbral_planks")))
                ;

               public static void register() {        register_treated_plank("compat/cinderscapes/treated_scorched_planks", TREATED_SCORCHED_PLANKS, "cinderscapes", "scorched");
        register_treated_plank("compat/cinderscapes/treated_umbral_planks", TREATED_UMBRAL_PLANKS, "cinderscapes", "umbral");

        }
    }