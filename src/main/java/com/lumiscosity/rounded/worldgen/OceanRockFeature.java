package com.lumiscosity.rounded.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;

public class OceanRockFeature extends Feature<SimpleBlockConfiguration> {
    public OceanRockFeature(Codec<SimpleBlockConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<SimpleBlockConfiguration> context) {
        BlockPos origin = context.origin();
        WorldGenLevel structureWorldAccess = context.level();
        RandomSource random = context.random();

        SimpleBlockConfiguration SimpleBlockFeatureConfig;
        for (SimpleBlockFeatureConfig = context.config(); origin.getY() > structureWorldAccess.getMinY() + 3; origin = origin.below()) {
            if (!structureWorldAccess.isEmptyBlock(origin.below())) {
                BlockState blockState = structureWorldAccess.getBlockState(origin.below());
                if (blockState.is(BlockTags.SUBSTRATE_OVERWORLD) || blockState.is(BlockTags.BASE_STONE_OVERWORLD) || blockState.is(BlockTags.BASE_STONE_NETHER)) {
                    break;
                }
            }
        }

        if (origin.getY() <= structureWorldAccess.getMinY() + 3) {
            return false;
        } else {
            int[] heights = {
                    random.nextInt(7), random.nextInt(8), random.nextInt(7),
                    random.nextInt(8), random.nextInt(9), random.nextInt(8),
                    random.nextInt(7), random.nextInt(8), random.nextInt(7)
            };

            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            for (int i = 0; i < 9; i++) {
                pos.set(origin.getX() + i % 3,origin.getY() - random.nextInt(3),origin.getZ() + i / 3);
                for (int j = 0; j < heights[i]; j++) {
                    structureWorldAccess.setBlock(pos, SimpleBlockFeatureConfig.toPlace().getState(random, pos), Block.UPDATE_ALL);
                    pos.move(Direction.UP);
                }
            }

            return true;
        }
    }
}
