package com.lumiscosity.rounded.blocks;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.registry.LandPathTypeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.BaseCoralFanBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CoralBlock;
import net.minecraft.world.level.block.CoralFanBlock;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathType;

import static com.lumiscosity.rounded.Rounded.MOD_ID;

public class RegisterBlocks {

    // Vanilla treated planks
    public static final Block TREATED_OAK_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of().setId(key("treated_oak_planks")).mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
            );
    public static final Block TREATED_SPRUCE_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of()
                            .setId(key("treated_spruce_planks"))
                            .mapColor(MapColor.PODZOL)
                            .instrument(NoteBlockInstrument.BELL)
                            .strength(2.0F, 3.0F)
                            .sound(SoundType.WOOD)
                            .ignitedByLava()
            );
    public static final Block TREATED_BIRCH_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of()
                            .setId(key("treated_birch_planks"))
                            .mapColor(MapColor.SAND)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sound(SoundType.WOOD)
                            .ignitedByLava()
            );
    public static final Block TREATED_JUNGLE_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of().setId(key("treated_jungle_planks"))
                            .setId(key("treated_jungle_planks"))
                            .mapColor(MapColor.DIRT)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sound(SoundType.WOOD)
                            .ignitedByLava()
            );

    public static final Block TREATED_ACACIA_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of().setId(key("treated_acacia_planks")).mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
            );
    public static final Block TREATED_CHERRY_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of()
                            .setId(key("treated_cherry_planks"))
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sound(SoundType.CHERRY_WOOD)
                            .ignitedByLava()
            );
    public static final Block TREATED_DARK_OAK_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of().setId(key("treated_dark_oak_planks")).mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
            );
    public static final Block TREATED_MANGROVE_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of().setId(key("treated_mangrove_planks")).mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
            );
    public static final Block TREATED_BAMBOO_PLANKS = new TreatedPlank(
                    BlockBehaviour.Properties.of()
                            .setId(key("treated_bamboo_planks"))
                            .mapColor(MapColor.COLOR_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sound(SoundType.BAMBOO_WOOD)
                            .ignitedByLava()
            );
    public static final Block TREATED_CRIMSON_PLANKS = new Block(
                    BlockBehaviour.Properties.of().setId(key("treated_crimson_planks")).mapColor(MapColor.CRIMSON_STEM).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.NETHER_WOOD)
            );
    public static final Block TREATED_WARPED_PLANKS = new Block(
                    BlockBehaviour.Properties.of().setId(key("treated_warped_planks")).mapColor(MapColor.WARPED_STEM).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.NETHER_WOOD)
            );
    public static final Block TREATED_PALE_OAK_PLANKS = new TreatedPlank(
            BlockBehaviour.Properties.of().setId(key("treated_pale_oak_planks")).mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
    );

    // Lustershroom and related blocks
    public static final Block LUSTERSHROOM_PLANT = new LustershroomPlant(
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(MOD_ID, "huge_lustershroom")),
            BlockBehaviour.Properties.of()
                    .setId(key("lustershroom_plant"))
                    .mapColor(MapColor.COLOR_CYAN)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .lightLevel(state -> 3)
                    .hasPostProcess(Blocks::always)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block LUSTERSHROOM_BLOCK = new HugeMushroomBlock(
            BlockBehaviour.Properties.of()
                    .setId(key("lustershroom_block"))
                    .mapColor(MapColor.COLOR_CYAN)
                    .lightLevel(state -> 7)
                    .sound(SoundType.WOOD)
    );
    public static final Block LUSTER_CLUSTER = new Block(
            BlockBehaviour.Properties.of().setId(key("luster_cluster")).lightLevel(state -> 7).mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.CHIME).strength(1.5F).sound(SoundType.DRIPSTONE_BLOCK)
    );

    // Trough
    public static final Block TROUGH = new TroughBlock(
            BlockBehaviour.Properties.of().setId(key("trough")).mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(0.6F).sound(SoundType.WOOD).ignitedByLava().randomTicks()
    );

    // Smooth Prismarine
    public static final Block SMOOTH_PRISMARINE = new Block(
            BlockBehaviour.Properties.of().setId(key("smooth_prismarine")).mapColor(MapColor.DIAMOND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)
    );
    public static final Block SMOOTH_PRISMARINE_SLAB = new SlabBlock(
            BlockBehaviour.Properties.of().setId(key("smooth_prismarine_slab")).mapColor(MapColor.DIAMOND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)
    );

    // Chiseled Prismarine Bricks
    public static final Block CHISELED_PRISMARINE_BRICKS = new Block(
            BlockBehaviour.Properties.of().setId(key("chiseled_prismarine_bricks")).mapColor(MapColor.DIAMOND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)
    );

    // Prismarine Lantern
    public static final Block PRISMARINE_LANTERN = new LanternBlock(
                    BlockBehaviour.Properties.of()
                            .setId(key("prismarine_lantern"))
                            .mapColor(MapColor.METAL)
                            .forceSolidOn()
                            .requiresCorrectToolForDrops()
                            .strength(3.5F)
                            .sound(SoundType.LANTERN)
                            .lightLevel(state -> 15)
                            .noOcclusion()
                            .pushReaction(PushReaction.DESTROY)
    );

    // Bladderwrack and related blocks
    public static final Block DEAD_BLADDERWRACK = new BaseCoralFanBlock(
                    BlockBehaviour.Properties.of().setId(key("dead_bladderwrack")).mapColor(MapColor.TERRACOTTA_BROWN).forceSolidOn().instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().noCollision().instabreak()
    );
    public static final Block BLADDERWRACK = new CoralFanBlock(
                    DEAD_BLADDERWRACK,
                    BlockBehaviour.Properties.of()
                            .setId(key("bladderwrack"))
                            .mapColor(MapColor.DIRT)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.WET_GRASS)
                            .pushReaction(PushReaction.DESTROY)
    );
    public static final Block DEAD_BLADDERWRACK_BLOCK = new Block(BlockBehaviour.Properties.of()
            .setId(key("dead_bladderwrack_block"))
            .mapColor(MapColor.COLOR_GRAY)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(1.5F, 6.0F)
    );
    public static final Block BLADDERWRACK_BLOCK = new CoralBlock(DEAD_BLADDERWRACK_BLOCK, BlockBehaviour.Properties.of()
            .setId(key("bladderwrack_block"))
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(1.5F, 6.0F)
            .sound(SoundType.CORAL_BLOCK));

    // Moisture Detector
    public static final Block MOISTURE_DETECTOR = new MoistureDetectorBlock(
            BlockBehaviour.Properties.of().setId(key("moisture_detector")).mapColor(MapColor.DIAMOND).instrument(NoteBlockInstrument.BASEDRUM).strength(1.5F, 6.0F)
    );
    public static final BlockEntityType<MoistureDetectorBlock.MoistureDetectorBlockEntity> MOISTURE_DETECTOR_BE = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "moisture_detector"),
            FabricBlockEntityTypeBuilder.create(MoistureDetectorBlock.MoistureDetectorBlockEntity::new, MOISTURE_DETECTOR).build()
    );



    public static void initBlocks() {
        register_treated_plank("treated_oak_planks", TREATED_OAK_PLANKS, "minecraft", "oak");
        register_treated_plank("treated_spruce_planks", TREATED_SPRUCE_PLANKS, "minecraft", "spruce");
        register_treated_plank("treated_birch_planks", TREATED_BIRCH_PLANKS, "minecraft", "birch");
        register_treated_plank("treated_jungle_planks", TREATED_JUNGLE_PLANKS, "minecraft", "jungle");
        register_treated_plank("treated_acacia_planks", TREATED_ACACIA_PLANKS, "minecraft", "acacia");
        register_treated_plank("treated_cherry_planks", TREATED_CHERRY_PLANKS, "minecraft", "cherry");
        register_treated_plank("treated_dark_oak_planks", TREATED_DARK_OAK_PLANKS, "minecraft", "dark_oak");
        register_treated_plank("treated_mangrove_planks", TREATED_MANGROVE_PLANKS, "minecraft", "mangrove");
        register_treated_plank("treated_bamboo_planks", TREATED_BAMBOO_PLANKS, "minecraft", "bamboo");
        register_treated_plank("treated_crimson_planks", TREATED_CRIMSON_PLANKS, "minecraft", "crimson");
        register_treated_plank("treated_warped_planks", TREATED_WARPED_PLANKS, "minecraft", "warped");
        register_treated_plank("treated_pale_oak_planks", TREATED_PALE_OAK_PLANKS, "minecraft", "pale_oak");

        register_block("lustershroom", LUSTERSHROOM_PLANT);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "red_mushroom")), LUSTERSHROOM_PLANT);
        });
        register_block("lustershroom_block", LUSTERSHROOM_BLOCK);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "red_mushroom_block")), LUSTERSHROOM_BLOCK);
        });
        register_block("luster_cluster", LUSTER_CLUSTER);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(content -> {
            content.accept(LUSTER_CLUSTER);
        });

        register_block("trough", TROUGH);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "composter")), TROUGH);
        });

        register_block("smooth_prismarine", SMOOTH_PRISMARINE);
        register_block("smooth_prismarine_slab", SMOOTH_PRISMARINE_SLAB);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "prismarine_slab")), SMOOTH_PRISMARINE);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath(MOD_ID, "smooth_prismarine")), SMOOTH_PRISMARINE_SLAB);
        });

        register_block("chiseled_prismarine_bricks", CHISELED_PRISMARINE_BRICKS);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "prismarine_brick_slab")), CHISELED_PRISMARINE_BRICKS);
        });

        register_block("prismarine_lantern", PRISMARINE_LANTERN);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "soul_lantern")), PRISMARINE_LANTERN);
        });

        register_block("dead_bladderwrack", DEAD_BLADDERWRACK);
        register_block("bladderwrack", BLADDERWRACK);
        register_block("dead_bladderwrack_block", DEAD_BLADDERWRACK_BLOCK);
        register_block("bladderwrack_block", BLADDERWRACK_BLOCK);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "dead_horn_coral_fan")), DEAD_BLADDERWRACK);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "horn_coral_fan")), BLADDERWRACK);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "dead_horn_coral_block")), DEAD_BLADDERWRACK_BLOCK);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "horn_coral_block")), BLADDERWRACK_BLOCK);
        });

        register_block("moisture_detector", MOISTURE_DETECTOR);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("minecraft", "daylight_detector")), MOISTURE_DETECTOR);
        });
    }

    public static void register_treated_plank(String name, Block block, String source_mod, String plank_type) {
        register_block(name, block);
        LandPathTypeRegistry.register(block, PathType.DAMAGING, PathType.DAMAGING);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath(source_mod, plank_type + "_planks")), block);
        });
    }

    public static void register_treated_plank(String name, BlockBehaviour.Properties blockSettings, String source_mod, String plank_type) {
        var block = new TreatedPlank(blockSettings.setId(key(name)));
        var item = new BlockItem(block, blockItemSettings(name));
        register_block(name, block, item);
        LandPathTypeRegistry.register(block, PathType.DAMAGING, PathType.DAMAGING);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath(source_mod, plank_type + "_planks")), item);
        });
    }

    private static void register_block(String name, Block block, Item item) {
        Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, name), block);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name), item);
    }

    private static void register_block(String name, Block block) {
        var item = new BlockItem(block, blockItemSettings(name));
        Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, name), block);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name), item);
    }

    private static ResourceKey<Block> key(String id) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, id));
    }

    private static Item.Properties settings(String id) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, id)));
    }

    private static Item.Properties blockItemSettings(String id) {
        return settings(id).useBlockDescriptionPrefix();
    }
}