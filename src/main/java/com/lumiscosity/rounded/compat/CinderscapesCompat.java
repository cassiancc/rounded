package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class CinderscapesCompat {
                public static final BlockBehaviour.Properties TREATED_SCORCHED_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("cinderscapes", "scorched_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_UMBRAL_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("cinderscapes", "umbral_planks")))
                ;

               public static void register() {        register_treated_plank("compat/cinderscapes/treated_scorched_planks", TREATED_SCORCHED_PLANKS, "cinderscapes", "scorched");
        register_treated_plank("compat/cinderscapes/treated_umbral_planks", TREATED_UMBRAL_PLANKS, "cinderscapes", "umbral");

        }
    }