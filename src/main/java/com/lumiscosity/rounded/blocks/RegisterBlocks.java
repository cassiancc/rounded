package com.lumiscosity.rounded.blocks;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.registry.LandPathNodeTypesRegistry;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import static com.lumiscosity.rounded.Rounded.MOD_ID;

public class RegisterBlocks {

    // Vanilla treated planks
    public static final Block TREATED_OAK_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create().registryKey(key("treated_oak_planks")).mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()
            );
    public static final Block TREATED_SPRUCE_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create()
                            .registryKey(key("treated_spruce_planks"))
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BELL)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            );
    public static final Block TREATED_BIRCH_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create()
                            .registryKey(key("treated_birch_planks"))
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            );
    public static final Block TREATED_JUNGLE_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create().registryKey(key("treated_jungle_planks"))
                            .registryKey(key("treated_jungle_planks"))
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            );

    public static final Block TREATED_ACACIA_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create().registryKey(key("treated_acacia_planks")).mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()
            );
    public static final Block TREATED_CHERRY_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create()
                            .registryKey(key("treated_cherry_planks"))
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.CHERRY_WOOD)
                            .burnable()
            );
    public static final Block TREATED_DARK_OAK_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create().registryKey(key("treated_dark_oak_planks")).mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()
            );
    public static final Block TREATED_MANGROVE_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create().registryKey(key("treated_mangrove_planks")).mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()
            );
    public static final Block TREATED_BAMBOO_PLANKS = new TreatedPlank(
                    AbstractBlock.Settings.create()
                            .registryKey(key("treated_bamboo_planks"))
                            .mapColor(MapColor.YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.BAMBOO_WOOD)
                            .burnable()
            );
    public static final Block TREATED_CRIMSON_PLANKS = new Block(
                    AbstractBlock.Settings.create().registryKey(key("treated_crimson_planks")).mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD)
            );
    public static final Block TREATED_WARPED_PLANKS = new Block(
                    AbstractBlock.Settings.create().registryKey(key("treated_warped_planks")).mapColor(MapColor.DARK_AQUA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD)
            );
    public static final Block TREATED_PALE_OAK_PLANKS = new TreatedPlank(
            AbstractBlock.Settings.create().registryKey(key("treated_pale_oak_planks")).mapColor(MapColor.WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()
    );

    // Lustershroom and related blocks
    public static final Block LUSTERSHROOM_PLANT = new LustershroomPlant(
            RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(MOD_ID, "huge_lustershroom")),
            AbstractBlock.Settings.create()
                    .registryKey(key("lustershroom_plant"))
                    .mapColor(MapColor.CYAN)
                    .noCollision()
                    .ticksRandomly()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.GRASS)
                    .luminance(state -> 3)
                    .postProcess(Blocks::always)
                    .pistonBehavior(PistonBehavior.DESTROY)
    );
    public static final Block LUSTERSHROOM_BLOCK = new MushroomBlock(
            AbstractBlock.Settings.create()
                    .registryKey(key("lustershroom_block"))
                    .mapColor(MapColor.CYAN)
                    .luminance(state -> 7)
                    .sounds(BlockSoundGroup.WOOD)
    );
    public static final Block LUSTER_CLUSTER = new Block(
            AbstractBlock.Settings.create().registryKey(key("luster_cluster")).luminance(state -> 7).mapColor(MapColor.CYAN).instrument(NoteBlockInstrument.CHIME).strength(1.5F).sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
    );

    // Trough
    public static final Block TROUGH = new TroughBlock(
            AbstractBlock.Settings.create().registryKey(key("trough")).mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(0.6F).sounds(BlockSoundGroup.WOOD).burnable().ticksRandomly()
    );

    // Smooth Prismarine
    public static final Block SMOOTH_PRISMARINE = new Block(
            AbstractBlock.Settings.create().registryKey(key("smooth_prismarine")).mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)
    );
    public static final Block SMOOTH_PRISMARINE_SLAB = new SlabBlock(
            AbstractBlock.Settings.create().registryKey(key("smooth_prismarine_slab")).mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)
    );

    // Chiseled Prismarine Bricks
    public static final Block CHISELED_PRISMARINE_BRICKS = new Block(
            AbstractBlock.Settings.create().registryKey(key("chiseled_prismarine_bricks")).mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)
    );

    // Prismarine Lantern
    public static final Block PRISMARINE_LANTERN = new LanternBlock(
                    AbstractBlock.Settings.create()
                            .registryKey(key("prismarine_lantern"))
                            .mapColor(MapColor.IRON_GRAY)
                            .solid()
                            .requiresTool()
                            .strength(3.5F)
                            .sounds(BlockSoundGroup.LANTERN)
                            .luminance(state -> 15)
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
    );

    // Bladderwrack and related blocks
    public static final Block DEAD_BLADDERWRACK = new DeadCoralFanBlock(
                    AbstractBlock.Settings.create().registryKey(key("dead_bladderwrack")).mapColor(MapColor.TERRACOTTA_BROWN).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()
    );
    public static final Block BLADDERWRACK = new CoralFanBlock(
                    DEAD_BLADDERWRACK,
                    AbstractBlock.Settings.create()
                            .registryKey(key("bladderwrack"))
                            .mapColor(MapColor.DIRT_BROWN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.WET_GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
    );
    public static final Block DEAD_BLADDERWRACK_BLOCK = new Block(AbstractBlock.Settings.create()
            .registryKey(key("dead_bladderwrack_block"))
            .mapColor(MapColor.GRAY)
            .solid()
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)
    );
    public static final Block BLADDERWRACK_BLOCK = new CoralBlockBlock(DEAD_BLADDERWRACK_BLOCK, AbstractBlock.Settings.create()
            .registryKey(key("bladderwrack_block"))
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.CORAL));

    // Moisture Detector
    public static final Block MOISTURE_DETECTOR = new MoistureDetectorBlock(
            AbstractBlock.Settings.create().registryKey(key("moisture_detector")).mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(1.5F, 6.0F)
    );
    public static final BlockEntityType<MoistureDetectorBlock.MoistureDetectorBlockEntity> MOISTURE_DETECTOR_BE = Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            Identifier.of(MOD_ID, "moisture_detector"),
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
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "red_mushroom")), LUSTERSHROOM_PLANT);
        });
        register_block("lustershroom_block", LUSTERSHROOM_BLOCK);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "red_mushroom_block")), LUSTERSHROOM_BLOCK);
        });
        register_block("luster_cluster", LUSTER_CLUSTER);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> {
            content.add(LUSTER_CLUSTER);
        });

        register_block("trough", TROUGH);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "composter")), TROUGH);
        });

        register_block("smooth_prismarine", SMOOTH_PRISMARINE);
        register_block("smooth_prismarine_slab", SMOOTH_PRISMARINE_SLAB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "prismarine_slab")), SMOOTH_PRISMARINE);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of(MOD_ID, "smooth_prismarine")), SMOOTH_PRISMARINE_SLAB);
        });

        register_block("chiseled_prismarine_bricks", CHISELED_PRISMARINE_BRICKS);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "prismarine_brick_slab")), CHISELED_PRISMARINE_BRICKS);
        });

        register_block("prismarine_lantern", PRISMARINE_LANTERN);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "soul_lantern")), PRISMARINE_LANTERN);
        });

        register_block("dead_bladderwrack", DEAD_BLADDERWRACK);
        register_block("bladderwrack", BLADDERWRACK);
        register_block("dead_bladderwrack_block", DEAD_BLADDERWRACK_BLOCK);
        register_block("bladderwrack_block", BLADDERWRACK_BLOCK);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "dead_horn_coral_fan")), DEAD_BLADDERWRACK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "horn_coral_fan")), BLADDERWRACK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "dead_horn_coral_block")), DEAD_BLADDERWRACK_BLOCK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "horn_coral_block")), BLADDERWRACK_BLOCK);
        });

        register_block("moisture_detector", MOISTURE_DETECTOR);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of("minecraft", "daylight_detector")), MOISTURE_DETECTOR);
        });
    }

    public static void register_treated_plank(String name, Block block, String source_mod, String plank_type) {
        register_block(name, block);
        LandPathNodeTypesRegistry.register(block, PathNodeType.DAMAGE_OTHER, PathNodeType.DAMAGE_OTHER);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of(source_mod, plank_type + "_planks")), block);
        });
    }

    public static void register_treated_plank(String name, AbstractBlock.Settings blockSettings, String source_mod, String plank_type) {
        var block = new TreatedPlank(blockSettings.registryKey(key(name)));
        var item = new BlockItem(block, blockItemSettings(name));
        register_block(name, block, item);
        LandPathNodeTypesRegistry.register(block, PathNodeType.DAMAGE_OTHER, PathNodeType.DAMAGE_OTHER);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> {
            content.addAfter(Registries.BLOCK.get(Identifier.of(source_mod, plank_type + "_planks")), item);
        });
    }

    private static void register_block(String name, Block block, Item item) {
        Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, name), block);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    private static void register_block(String name, Block block) {
        var item = new BlockItem(block, blockItemSettings(name));
        Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, name), block);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    private static RegistryKey<Block> key(String id) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MOD_ID, id));
    }

    private static Item.Settings settings(String id) {
        return new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, id)));
    }

    private static Item.Settings blockItemSettings(String id) {
        return settings(id).useBlockPrefixedTranslationKey();
    }
}