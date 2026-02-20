package com.lumiscosity.rounded.misc;

import com.lumiscosity.rounded.blocks.RegisterBlocks;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.villager.VillagerTrades;

public class RegisterTrades {
    public static void initTrades() {
        TradeOfferHelper.registerWanderingTraderOffers(
                factories -> {
                    new VillagerTrades.ItemsForEmeralds(RegisterBlocks.LUSTERSHROOM_PLANT, 1, 1, 12, 1);
                    new VillagerTrades.ItemsForEmeralds(RegisterBlocks.BLADDERWRACK, 1, 6, 12, 1);
                });
    }
}
