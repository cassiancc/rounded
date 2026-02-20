package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class BetterendCompat {
                public static final BlockBehaviour.Properties TREATED_DRAGON_TREE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "dragon_tree_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_END_LOTUS_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "end_lotus_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_HELIX_TREE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "helix_tree_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_JELLYSHROOM_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "jellyshroom_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_LACUGROVE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "lacugrove_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_LUCERNIA_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "lucernia_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_MOSSY_GLOWSHROOM_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "mossy_glowshroom_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_PYTHADENDRON_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "pythadendron_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_TENANEA_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "tenanea_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_UMBRELLA_TREE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betterend", "umbrella_tree_planks")))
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