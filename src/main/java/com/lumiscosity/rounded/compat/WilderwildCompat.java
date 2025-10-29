package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class WilderwildCompat {
                public static final AbstractBlock.Settings TREATED_BAOBAB_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;
            
                public static final AbstractBlock.Settings TREATED_CYPRESS_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;
            
                public static final AbstractBlock.Settings TREATED_PALM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("minecraft", "oak_planks")))
                ;

               public static void register() {        register_treated_plank("compat/wilderwild/treated_baobab_planks", TREATED_BAOBAB_PLANKS, "wilderwild", "baobab");
        register_treated_plank("compat/wilderwild/treated_cypress_planks", TREATED_CYPRESS_PLANKS, "wilderwild", "cypress");
        register_treated_plank("compat/wilderwild/treated_palm_planks", TREATED_PALM_PLANKS, "wilderwild", "palm");

        }
    }