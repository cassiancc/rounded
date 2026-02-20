package com.lumiscosity.rounded;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.BLADDERWRACK;

public class RegisterMisc {
    public static void initMisc() {
        CompostingChanceRegistry.INSTANCE.add(BLADDERWRACK, 0.3f);
        LootTableEvents.MODIFY.register((key, tableBuilder, source, lookup) -> {
            if (BuiltInLootTables.FISHING_JUNK.equals(key)) {
                LootPool.Builder poolBuilder = LootPool.lootPool().add(LootItem.lootTableItem(BLADDERWRACK).setWeight(10));
                tableBuilder.withPool(poolBuilder);
            }
        });
    }
}
