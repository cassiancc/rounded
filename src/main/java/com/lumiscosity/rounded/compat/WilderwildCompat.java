package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class WilderwildCompat {
                public static final BlockBehaviour.Properties TREATED_BAOBAB_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_CYPRESS_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_PALM_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

               public static void register() {        register_treated_plank("compat/wilderwild/treated_baobab_planks", TREATED_BAOBAB_PLANKS, "wilderwild", "baobab");
        register_treated_plank("compat/wilderwild/treated_cypress_planks", TREATED_CYPRESS_PLANKS, "wilderwild", "cypress");
        register_treated_plank("compat/wilderwild/treated_palm_planks", TREATED_PALM_PLANKS, "wilderwild", "palm");

        }
    }