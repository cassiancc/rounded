package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class BetternetherCompat {
                public static final BlockBehaviour.Properties TREATED_ANCHOR_TREE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "anchor_tree_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_MUSHROOM_FIR_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "mushroom_fir_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_NETHER_MUSHROOM_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "nether_mushroom_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_NETHER_REED_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "nether_reed_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_NETHER_SAKURA_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "nether_sakura_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_RUBEUS_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "rubeus_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_STALAGNATE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "stalagnate_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_WART_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "wart_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_WILLOW_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("betternether", "willow_planks")))
                ;

               public static void register() {        register_treated_plank("compat/betternether/treated_anchor_tree_planks", TREATED_ANCHOR_TREE_PLANKS, "betternether", "anchor_tree");
        register_treated_plank("compat/betternether/treated_mushroom_fir_planks", TREATED_MUSHROOM_FIR_PLANKS, "betternether", "mushroom_fir");
        register_treated_plank("compat/betternether/treated_nether_mushroom_planks", TREATED_NETHER_MUSHROOM_PLANKS, "betternether", "nether_mushroom");
        register_treated_plank("compat/betternether/treated_nether_reed_planks", TREATED_NETHER_REED_PLANKS, "betternether", "nether_reed");
        register_treated_plank("compat/betternether/treated_nether_sakura_planks", TREATED_NETHER_SAKURA_PLANKS, "betternether", "nether_sakura");
        register_treated_plank("compat/betternether/treated_rubeus_planks", TREATED_RUBEUS_PLANKS, "betternether", "rubeus");
        register_treated_plank("compat/betternether/treated_stalagnate_planks", TREATED_STALAGNATE_PLANKS, "betternether", "stalagnate");
        register_treated_plank("compat/betternether/treated_wart_planks", TREATED_WART_PLANKS, "betternether", "wart");
        register_treated_plank("compat/betternether/treated_willow_planks", TREATED_WILLOW_PLANKS, "betternether", "willow");

        }
    }