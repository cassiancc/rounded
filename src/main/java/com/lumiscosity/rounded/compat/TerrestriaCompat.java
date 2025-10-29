package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class TerrestriaCompat {
                public static final AbstractBlock.Settings TREATED_CYPRESS_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_HEMLOCK_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")));

                public static final AbstractBlock.Settings TREATED_JAPANESE_MAPLE_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_RAINBOW_EUCALYPTUS_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_REDWOOD_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_RUBBER_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_SAKURA_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_WILLOW_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

            
                public static final AbstractBlock.Settings TREATED_YUCCA_PALM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

               public static void register() {        register_treated_plank("compat/terrestria/treated_cypress_planks", TREATED_CYPRESS_PLANKS, "terrestria", "cypress");
        register_treated_plank("compat/terrestria/treated_hemlock_planks", TREATED_HEMLOCK_PLANKS, "terrestria", "hemlock");
        register_treated_plank("compat/terrestria/treated_japanese_maple_planks", TREATED_JAPANESE_MAPLE_PLANKS, "terrestria", "japanese_maple");
        register_treated_plank("compat/terrestria/treated_rainbow_eucalyptus_planks", TREATED_RAINBOW_EUCALYPTUS_PLANKS, "terrestria", "rainbow_eucalyptus");
        register_treated_plank("compat/terrestria/treated_redwood_planks", TREATED_REDWOOD_PLANKS, "terrestria", "redwood");
        register_treated_plank("compat/terrestria/treated_rubber_planks", TREATED_RUBBER_PLANKS, "terrestria", "rubber");
        register_treated_plank("compat/terrestria/treated_sakura_planks",TREATED_SAKURA_PLANKS, "terrestria", "sakura");
        register_treated_plank("compat/terrestria/treated_willow_planks", TREATED_WILLOW_PLANKS, "terrestria", "willow");
        register_treated_plank("compat/terrestria/treated_yucca_palm_planks", TREATED_YUCCA_PALM_PLANKS, "terrestria", "yucca_palm");

        }
    }