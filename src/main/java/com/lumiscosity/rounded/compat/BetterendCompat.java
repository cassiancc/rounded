package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class BetterendCompat {
                public static final AbstractBlock.Settings TREATED_DRAGON_TREE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "dragon_tree_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_END_LOTUS_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "end_lotus_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_HELIX_TREE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "helix_tree_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_JELLYSHROOM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "jellyshroom_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_LACUGROVE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "lacugrove_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_LUCERNIA_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "lucernia_planks")))
                ;


                public static final AbstractBlock.Settings TREATED_MOSSY_GLOWSHROOM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "mossy_glowshroom_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_PYTHADENDRON_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "pythadendron_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_TENANEA_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "tenanea_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_UMBRELLA_TREE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("betterend", "umbrella_tree_planks")))
                ;

               public static void register() {        register_treated_plank("compat/betterend/treated_dragon_tree_planks", TREATED_DRAGON_TREE_PLANKS, "betterend", "dragon_tree");
        register_treated_plank("compat/betterend/treated_end_lotus_planks", TREATED_END_LOTUS_PLANKS, "betterend", "end_lotus");
        register_treated_plank("compat/betterend/treated_helix_tree_planks", TREATED_HELIX_TREE_PLANKS, "betterend", "helix_tree");
        register_treated_plank("compat/betterend/treated_jellyshroom_planks", TREATED_JELLYSHROOM_PLANKS, "betterend", "jellyshroom");
        register_treated_plank("compat/betterend/treated_lacugrove_planks", TREATED_LACUGROVE_PLANKS, "betterend", "lacugrove");
        register_treated_plank("compat/betterend/treated_lucernia_planks", TREATED_LUCERNIA_PLANKS, "betterend", "lucernia");
        register_treated_plank("compat/betterend/treated_mossy_glowshroom_planks", TREATED_MOSSY_GLOWSHROOM_PLANKS, "betterend", "mossy_glowshroom");
        register_treated_plank("compat/betterend/treated_pythadendron_planks", TREATED_PYTHADENDRON_PLANKS, "betterend", "pythadendron");
        register_treated_plank("compat/betterend/treated_tenanea_planks", TREATED_TENANEA_PLANKS, "betterend", "tenanea");
        register_treated_plank("compat/betterend/treated_umbrella_tree_planks", TREATED_UMBRELLA_TREE_PLANKS, "betterend", "umbrella_tree");

        }
    }