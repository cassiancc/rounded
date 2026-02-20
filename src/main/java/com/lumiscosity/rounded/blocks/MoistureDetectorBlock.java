package com.lumiscosity.rounded.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.MOISTURE_DETECTOR_BE;

public class MoistureDetectorBlock extends BaseEntityBlock {
    public static final MapCodec<MoistureDetectorBlock> CODEC = simpleCodec(MoistureDetectorBlock::new);
    public static final IntegerProperty POWER = BlockStateProperties.POWER;
    public static final BooleanProperty CHECK_LEVEL = BooleanProperty.create("check_level");

    @Override
    public MapCodec<MoistureDetectorBlock> codec() {
        return CODEC;
    }

    public MoistureDetectorBlock(BlockBehaviour.Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(POWER, 0).setValue(CHECK_LEVEL, false));
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter world, BlockPos pos, Direction direction) {
        return state.getValue(POWER);
    }

    public static void updateState(BlockState state, Level world, BlockPos pos) {
        BlockPos check_pos = pos.above();
        if (state.getValue(CHECK_LEVEL)) {
            if (world.getBlockState(check_pos).is(Blocks.WATER)) {
                getWaterLevel(state, world, pos, world.getFluidState(check_pos));
            } else if (world.getBlockState(check_pos).hasProperty(BlockStateProperties.WATERLOGGED) ? world.getBlockState(check_pos).getValue(BlockStateProperties.WATERLOGGED) : false) {
                if (state.getValue(POWER) != 9) {
                    world.setBlock(pos, state.setValue(POWER, 9), Block.UPDATE_ALL);
                }
            } else {
                if (state.getValue(POWER) != 0) {
                    world.setBlock(pos, state.setValue(POWER, 0), Block.UPDATE_ALL);
                }
            }
        } else if (world.getBlockState(check_pos).is(Blocks.AIR) && world.isRainingAt(check_pos)) {
            getRainLevel(state, world, pos);
        } else {
            if (state.getValue(POWER) != 0) {
                world.setBlock(pos, state.setValue(POWER, 0), Block.UPDATE_ALL);
            }
        }
    }

    public static void getWaterLevel(BlockState state, Level world, BlockPos pos, FluidState water) {
        int i = water.getAmount();
        if (state.getValue(POWER) != i) {
            world.setBlock(pos, state.setValue(POWER, i), Block.UPDATE_ALL);
        }
    }

    public static void getRainLevel(BlockState state, Level world, BlockPos pos) {
        int i = world.isRaining() ? world.isThundering() ? 15 : 7 : 0;
        if (state.getValue(POWER) != i) {
            world.setBlock(pos, state.setValue(POWER, i), Block.UPDATE_ALL);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (player.mayBuild()) {
            if (world.isClientSide()) {
                return InteractionResult.SUCCESS;
            } else {
                BlockState blockState = state.cycle(CHECK_LEVEL);
                world.setBlock(pos, blockState, Block.UPDATE_CLIENTS);
                world.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockState));
                updateState(blockState, world, pos);
                return InteractionResult.CONSUME;
            }
        } else {
            return super.useWithoutItem(state, world, pos, player, hit);
        }
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    public static class MoistureDetectorBlockEntity extends BlockEntity {
        public MoistureDetectorBlockEntity(BlockPos pos, BlockState state) {
            super(MOISTURE_DETECTOR_BE, pos, state);
        }
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MoistureDetectorBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
        return !world.isClientSide() ? createTickerHelper(type, MOISTURE_DETECTOR_BE, MoistureDetectorBlock::tick) : null;
    }

    private static void tick(Level world, BlockPos pos, BlockState state, MoistureDetectorBlockEntity blockEntity) {
        if (world.getGameTime() % 2L == 0L) {
            updateState(state, world, pos);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWER, MoistureDetectorBlock.CHECK_LEVEL);
    }
}
