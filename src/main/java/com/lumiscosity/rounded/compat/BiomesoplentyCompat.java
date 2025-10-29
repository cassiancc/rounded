package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class BiomesoplentyCompat {
                public static final AbstractBlock.Settings TREATED_DEAD_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "dead_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_EMPYREAL_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "empyreal_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_FIR_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "fir_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_HELLBARK_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "hellbark_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_JACARANDA_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "jacaranda_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_MAGIC_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "magic_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_MAHOGANY_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "mahogany_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_MAPLE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "maple_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_PALM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "palm_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_PINE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "pine_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_REDWOOD_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "redwood_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_UMBRAN_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "umbran_planks")))
                ;
            
            
                public static final AbstractBlock.Settings TREATED_WILLOW_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("biomesoplenty", "willow_planks")))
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
        register_treated_plank("compat/biomesoplenty/treated_redwood_planks", TREATED_REDWOOD_PLANKS,"biomesoplenty", "redwood");
        register_treated_plank("compat/biomesoplenty/treated_umbran_planks", TREATED_UMBRAN_PLANKS, "biomesoplenty", "umbran");
        register_treated_plank("compat/biomesoplenty/treated_willow_planks", TREATED_WILLOW_PLANKS, "biomesoplenty", "willow");

        }
    }