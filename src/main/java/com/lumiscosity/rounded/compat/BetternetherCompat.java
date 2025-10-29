package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class BetternetherCompat {
                public static final AbstractBlock.Settings TREATED_ANCHOR_TREE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "anchor_tree_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_MUSHROOM_FIR_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "mushroom_fir_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_NETHER_MUSHROOM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "nether_mushroom_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_NETHER_REED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "nether_reed_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_NETHER_SAKURA_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "nether_sakura_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_RUBEUS_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "rubeus_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_STALAGNATE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "stalagnate_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_WART_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "wart_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_WILLOW_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betternether", "willow_planks")))
                ;

               public static void register() {        register_treated_plank("compat/betternether/treated_anchor_tree_planks", TREATED_ANCHOR_TREE_PLANKS, "betternether", "anchor_tree");
        register_treated_plank("compat/betternether/treated_mushroom_fir_planks", TREATED_MUSHROOM_FIR_PLANKS, "betternether", "mushroom_fir");
        register_treated_plank("compat/betternether/treated_nether_mushroom_planks", TREATED_NETHER_MUSHROOM_PLANKS, "betternether", "nether_mushroom");
        register_treated_plank("compat/betternether/treated_nether_reed_planks", TREATED_NETHER_REED_PLANKS, "betternether", "nether_reed");
        register_treated_plank("compat/betternether/treated_nether_sakura_planks", TREATED_NETHER_SAKURA_PLANKS, "betternether", "nether_sakura");
        register_treated_plank("compat/betternether/treated_rubeus_planks", TREATED_RUBEUS_PLANKS, "betternether", "rubeus");
        register_treated_plank("compat/betternether/treated_stalagnate_planks", TREATED_STALAGNATE_PLANKS, "betternether", "stalagnate");
        register_treated_plank("compat/betternether/treated_wart_planks", TREATED_WART_PLANKS,"betternether", "wart");
        register_treated_plank("compat/betternether/treated_willow_planks", TREATED_WILLOW_PLANKS, "betternether", "willow");

        }
    }