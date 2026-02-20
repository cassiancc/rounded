package com.lumiscosity.rounded.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.AbstractHugeMushroomFeature;
import net.minecraft.world.level.levelgen.feature.configurations.HugeMushroomFeatureConfiguration;

public class HugeLustershroomFeature extends AbstractHugeMushroomFeature {
    public HugeLustershroomFeature(Codec<HugeMushroomFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    protected void makeCap(LevelAccessor world, RandomSource random, BlockPos start, int y, BlockPos.MutableBlockPos mutable, HugeMushroomFeatureConfiguration config) {
        boolean e = false;
        for (int i = y - 3; i <= y; i++) {
            int j = i < y ? config.foliageRadius() : config.foliageRadius() - 1;
            int k = config.foliageRadius() - 2;
            if (i == y - 3) {
                for (int l = -j; l <= j; l += 4) {
                    for (int m = -j; m <= j; m += 4) {
                        mutable.setWithOffset(start, l, i, m);
                        BlockState blockState = config.capProvider().getState(random, start);
                        if (blockState.hasProperty(HugeMushroomBlock.WEST)
                                && blockState.hasProperty(HugeMushroomBlock.EAST)
                                && blockState.hasProperty(HugeMushroomBlock.NORTH)
                                && blockState.hasProperty(HugeMushroomBlock.SOUTH)
                                && blockState.hasProperty(HugeMushroomBlock.UP)) {
                            blockState = blockState.setValue(HugeMushroomBlock.UP, true)
                                    .setValue(HugeMushroomBlock.WEST, false)
                                    .setValue(HugeMushroomBlock.EAST, false)
                                    .setValue(HugeMushroomBlock.NORTH, false)
                                    .setValue(HugeMushroomBlock.SOUTH, false);
                        }
                        this.setBlock(world, mutable, blockState);
                    }
                }
                j += 1;
                e = true;
            }

            for (int l = -j; l <= j; l++) {
                for (int m = -j; m <= j; m++) {
                    boolean bl = l == -j;
                    boolean bl2 = l == j;
                    boolean bl3 = m == -j;
                    boolean bl4 = m == j;
                    boolean bl5 = bl || bl2;
                    boolean bl6 = bl3 || bl4;
                    if (i >= y || bl5 != bl6) {
                        mutable.setWithOffset(start, l, i, m);
                        if (!world.getBlockState(mutable).isSolidRender()) {
                            BlockState blockState = config.capProvider().getState(random, start);
                            if (blockState.hasProperty(HugeMushroomBlock.WEST)
                                    && blockState.hasProperty(HugeMushroomBlock.EAST)
                                    && blockState.hasProperty(HugeMushroomBlock.NORTH)
                                    && blockState.hasProperty(HugeMushroomBlock.SOUTH)
                                    && blockState.hasProperty(HugeMushroomBlock.UP)) {
                                blockState = blockState.setValue(HugeMushroomBlock.UP, i >= y - 1 || e)
                                        .setValue(HugeMushroomBlock.WEST, l < -k)
                                        .setValue(HugeMushroomBlock.EAST, l > k)
                                        .setValue(HugeMushroomBlock.NORTH, m < -k)
                                        .setValue(HugeMushroomBlock.SOUTH, m > k);
                            }

                            this.setBlock(world, mutable, blockState);
                        }
                    }
                }
            }
        }
    }

    @Override
    protected int getTreeRadiusForHeight(int i, int j, int capSize, int y) {
        int k = 0;
        if (y < j && y >= j - 3) {
            k = capSize;
        } else if (y == j) {
            k = capSize;
        }

        return k;
    }
}
