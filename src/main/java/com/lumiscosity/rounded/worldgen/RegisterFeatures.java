package com.lumiscosity.rounded.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.HugeMushroomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;

import static com.lumiscosity.rounded.Rounded.MOD_ID;

public class RegisterFeatures {
    public static void initFeatures() {
        // Lustershroom patch and Huge Lustershroom
        register_feature("huge_lustershroom", new HugeLustershroomFeature(HugeMushroomFeatureConfiguration.CODEC));
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_lustershrooms"))),
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "lustershroom"))
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_more_lustershrooms"))),
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "lustershroom_extra"))
        );

        // Bladderwrack
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_bladderwrack"))),
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "bladderwrack"))
        );

        // Ocean rocks
        register_feature("ocean_rock", new OceanRockFeature(SimpleBlockConfiguration.CODEC));
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_andesite_ocean_rocks"))),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "andesite_ocean_rock"))
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_diorite_ocean_rocks"))),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "diorite_ocean_rock"))
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_smooth_basalt_ocean_rocks"))),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "smooth_basalt_ocean_rock"))
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "has_lava_ocean_rocks"))),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "lava_ocean_rock"))
        );
    }

    private static <C extends FeatureConfiguration, F extends Feature<C>> void register_feature(String name, F feature) {
        Registry.register(BuiltInRegistries.FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, name), feature);
    }
}
