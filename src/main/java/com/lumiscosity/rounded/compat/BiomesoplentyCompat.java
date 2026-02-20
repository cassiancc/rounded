package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class BiomesoplentyCompat {
                public static final BlockBehaviour.Properties TREATED_DEAD_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "dead_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_EMPYREAL_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "empyreal_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_FIR_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "fir_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_HELLBARK_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "hellbark_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_JACARANDA_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "jacaranda_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_MAGIC_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "magic_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_MAHOGANY_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "mahogany_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_MAPLE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "maple_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_PALM_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "palm_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_PINE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "pine_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_REDWOOD_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "redwood_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_UMBRAN_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "umbran_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_WILLOW_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("biomesoplenty", "willow_planks")))
                ;

               public static void register() {        register_treated_plank("compat/biomesoplenty/treated_dead_planks", TREATED_DEAD_PLANKS, "biomesoplenty", "dead");
        register_treated_plank("compat/biomesoplenty/treated_empyreal_planks", TREATED_EMPYREAL_PLANKS, "biomesoplenty", "empyreal");
        register_treated_plank("compat/biomesoplenty/treated_fir_planks", TREATED_FIR_PLANKS, "biomesoplenty", "fir");
        register_treated_plank("compat/biomesoplenty/treated_hellbark_planks", TREATED_HELLBARK_PLANKS, "biomesoplenty", "hellbark");
        register_treated_plank("compat/biomesoplenty/treated_jacaranda_planks", TREATED_JACARANDA_PLANKS, "biomesoplenty", "jacaranda");
        register_treated_plank("compat/biomesoplenty/treated_magic_planks", TREATED_MAGIC_PLANKS, "biomesoplenty", "magic");
        register_treated_plank("compat/biomesoplenty/treated_mahogany_planks", TREATED_MAHOGANY_PLANKS, "biomesoplenty", "mahogany");
        register_treated_plank("compat/biomesoplenty/treated_maple_planks", TREATED_MAPLE_PLANKS, "biomesoplenty", "maple");
        register_treated_plank("compat/biomesoplenty/treated_palm_planks", TREATED_PALM_PLANKS, "biomesoplenty", "palm");
        register_treated_plank("compat/biomesoplenty/treated_pine_planks", TREATED_PINE_PLANKS, "biomesoplenty", "pine");
        register_treated_plank("compat/biomesoplenty/treated_redwood_planks", TREATED_REDWOOD_PLANKS, "biomesoplenty", "redwood");
        register_treated_plank("compat/biomesoplenty/treated_umbran_planks", TREATED_UMBRAN_PLANKS, "biomesoplenty", "umbran");
        register_treated_plank("compat/biomesoplenty/treated_willow_planks", TREATED_WILLOW_PLANKS, "biomesoplenty", "willow");

        }
    }