package com.lumiscosity.rounded.compat;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
            import net.minecraft.world.level.block.state.BlockBehaviour;

public class TerrestriaCompat {
                public static final BlockBehaviour.Properties TREATED_CYPRESS_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_HEMLOCK_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_JAPANESE_MAPLE_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_RAINBOW_EUCALYPTUS_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_REDWOOD_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_RUBBER_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_SAKURA_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_WILLOW_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

            
                public static final BlockBehaviour.Properties TREATED_YUCCA_PALM_PLANKS =
                    BlockBehaviour.Properties.ofFullCopy(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "oak_planks")))
                ;

               public static void register() {        register_treated_plank("compat/terrestria/treated_cypress_planks", TREATED_CYPRESS_PLANKS, "terrestria", "cypress");
        register_treated_plank("compat/terrestria/treated_hemlock_planks", TREATED_HEMLOCK_PLANKS, "terrestria", "hemlock");
        register_treated_plank("compat/terrestria/treated_japanese_maple_planks", TREATED_JAPANESE_MAPLE_PLANKS, "terrestria", "japanese_maple");
        register_treated_plank("compat/terrestria/treated_rainbow_eucalyptus_planks", TREATED_RAINBOW_EUCALYPTUS_PLANKS, "terrestria", "rainbow_eucalyptus");
        register_treated_plank("compat/terrestria/treated_redwood_planks", TREATED_REDWOOD_PLANKS, "terrestria", "redwood");
        register_treated_plank("compat/terrestria/treated_rubber_planks", TREATED_RUBBER_PLANKS, "terrestria", "rubber");
        register_treated_plank("compat/terrestria/treated_sakura_planks", TREATED_SAKURA_PLANKS, "terrestria", "sakura");
        register_treated_plank("compat/terrestria/treated_willow_planks", TREATED_WILLOW_PLANKS, "terrestria", "willow");
        register_treated_plank("compat/terrestria/treated_yucca_palm_planks", TREATED_YUCCA_PALM_PLANKS, "terrestria", "yucca_palm");

        }
    }