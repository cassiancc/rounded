package com.lumiscosity.rounded.mixin;

import com.lumiscosity.rounded.blocks.RegisterBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import org.spongepowered.asm.mixin.*;

@Mixin(ConduitBlockEntity.class)
public class ExtraConduitPowerMixin {
    @Shadow
    @Final
    @Mutable
    private static Block[] VALID_BLOCKS;

    static {
        VALID_BLOCKS = new Block[]{Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS, Blocks.SEA_LANTERN, Blocks.DARK_PRISMARINE, RegisterBlocks.CHISELED_PRISMARINE_BRICKS, RegisterBlocks.SMOOTH_PRISMARINE};
    }
}
