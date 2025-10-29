package com.lumiscosity.rounded;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.entry.ItemEntry;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.BLADDERWRACK;

public class RegisterMisc {
    public static void initMisc() {
        CompostingChanceRegistry.INSTANCE.add(BLADDERWRACK, 0.3f);
        LootTableEvents.MODIFY.register((key, tableBuilder, source, lookup) -> {
            if (LootTables.FISHING_JUNK_GAMEPLAY.equals(key)) {
                LootPool.Builder poolBuilder = LootPool.builder().with(ItemEntry.builder(BLADDERWRACK).weight(10));
                tableBuilder.pool(poolBuilder);
            }
        });
    }
}
