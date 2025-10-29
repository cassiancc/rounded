package com.lumiscosity.rounded.compat;

            import net.minecraft.block.AbstractBlock;
            import net.minecraft.block.Block;
            import net.minecraft.item.BlockItem;
            import net.minecraft.item.Item;
            import net.minecraft.registry.Registries;
            import net.minecraft.util.Identifier;

            import static com.lumiscosity.rounded.blocks.RegisterBlocks.register_treated_plank;

            public class PyriteCompat {
                public static final Block.Settings TREATED_WHITE_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "white_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_LIGHT_GRAY_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "light_gray_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_GRAY_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "gray_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_BLACK_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "black_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_BROWN_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "brown_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_RED_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "red_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_ORANGE_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "orange_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_HONEY_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "honey_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_YELLOW_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "yellow_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_POISONOUS_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "poisonous_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_LIME_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "lime_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_GREEN_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "green_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_GLOW_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "glow_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_CYAN_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "cyan_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_NOSTALGIA_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "nostalgia_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_STAR_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "star_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_LIGHT_BLUE_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "light_blue_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_BLUE_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "blue_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_PURPLE_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "purple_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_DRAGON_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "dragon_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_MAGENTA_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "magenta_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_ROSE_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "rose_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_PINK_STAINED_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "pink_stained_planks")))
                ;

            
                public static final Block.Settings TREATED_RED_MUSHROOM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "red_mushroom_planks")))
                ;

            
                public static final Block.Settings TREATED_BROWN_MUSHROOM_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "brown_mushroom_planks")))
                ;

            
                public static final Block.Settings TREATED_AZALEA_PLANKS =
                    Block.Settings.copy(Registries.BLOCK.get(Identifier.of("pyrite", "azalea_planks")))
                ;

               public static void register() {        register_treated_plank("compat/pyrite/treated_white_stained_planks", TREATED_WHITE_STAINED_PLANKS, "pyrite", "white_stained");
        register_treated_plank("compat/pyrite/treated_light_gray_stained_planks", TREATED_LIGHT_GRAY_STAINED_PLANKS, "pyrite", "light_gray_stained");
        register_treated_plank("compat/pyrite/treated_gray_stained_planks", TREATED_GRAY_STAINED_PLANKS, "pyrite", "gray_stained");
        register_treated_plank("compat/pyrite/treated_black_stained_planks", TREATED_BLACK_STAINED_PLANKS, "pyrite", "black_stained");
        register_treated_plank("compat/pyrite/treated_brown_stained_planks", TREATED_BROWN_STAINED_PLANKS, "pyrite", "brown_stained");
        register_treated_plank("compat/pyrite/treated_red_stained_planks", TREATED_RED_STAINED_PLANKS, "pyrite", "red_stained");
        register_treated_plank("compat/pyrite/treated_orange_stained_planks", TREATED_ORANGE_STAINED_PLANKS, "pyrite", "orange_stained");
        register_treated_plank("compat/pyrite/treated_honey_stained_planks", TREATED_HONEY_STAINED_PLANKS, "pyrite", "honey_stained");
        register_treated_plank("compat/pyrite/treated_yellow_stained_planks", TREATED_YELLOW_STAINED_PLANKS, "pyrite", "yellow_stained");
        register_treated_plank("compat/pyrite/treated_poisonous_stained_planks", TREATED_POISONOUS_STAINED_PLANKS, "pyrite", "poisonous_stained");
        register_treated_plank("compat/pyrite/treated_lime_stained_planks", TREATED_LIME_STAINED_PLANKS, "pyrite", "lime_stained");
        register_treated_plank("compat/pyrite/treated_green_stained_planks", TREATED_GREEN_STAINED_PLANKS, "pyrite", "green_stained");
        register_treated_plank("compat/pyrite/treated_glow_stained_planks", TREATED_GLOW_STAINED_PLANKS, "pyrite", "glow_stained");
        register_treated_plank("compat/pyrite/treated_cyan_stained_planks", TREATED_CYAN_STAINED_PLANKS, "pyrite", "cyan_stained");
        register_treated_plank("compat/pyrite/treated_nostalgia_stained_planks", TREATED_NOSTALGIA_STAINED_PLANKS, "pyrite", "nostalgia_stained");
        register_treated_plank("compat/pyrite/treated_star_stained_planks", TREATED_STAR_STAINED_PLANKS, "pyrite", "star_stained");
        register_treated_plank("compat/pyrite/treated_light_blue_stained_planks", TREATED_LIGHT_BLUE_STAINED_PLANKS, "pyrite", "light_blue_stained");
        register_treated_plank("compat/pyrite/treated_blue_stained_planks", TREATED_BLUE_STAINED_PLANKS, "pyrite", "blue_stained");
        register_treated_plank("compat/pyrite/treated_purple_stained_planks", TREATED_PURPLE_STAINED_PLANKS, "pyrite", "purple_stained");
        register_treated_plank("compat/pyrite/treated_dragon_stained_planks", TREATED_DRAGON_STAINED_PLANKS, "pyrite", "dragon_stained");
        register_treated_plank("compat/pyrite/treated_magenta_stained_planks", TREATED_MAGENTA_STAINED_PLANKS, "pyrite", "magenta_stained");
        register_treated_plank("compat/pyrite/treated_rose_stained_planks", TREATED_ROSE_STAINED_PLANKS, "pyrite", "rose_stained");
        register_treated_plank("compat/pyrite/treated_pink_stained_planks", TREATED_PINK_STAINED_PLANKS, "pyrite", "pink_stained");
        register_treated_plank("compat/pyrite/treated_red_mushroom_planks", TREATED_RED_MUSHROOM_PLANKS, "pyrite", "red_mushroom");
        register_treated_plank("compat/pyrite/treated_brown_mushroom_planks", TREATED_BROWN_MUSHROOM_PLANKS, "pyrite", "brown_mushroom");
        register_treated_plank("compat/pyrite/treated_azalea_planks", TREATED_AZALEA_PLANKS, "pyrite", "azalea");

        }
    }