package com.lumiscosity.rounded.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.TagKey;
import net.minecraft.util.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import static com.lumiscosity.rounded.Rounded.MOD_ID;
import static com.lumiscosity.rounded.misc.RegisterSounds.TROUGH_CONSUME;
import static com.lumiscosity.rounded.misc.RegisterSounds.TROUGH_FILL;

public class TroughBlock extends Block implements WorldlyContainerHolder {

    public static final MapCodec<TroughBlock> CODEC = simpleCodec(TroughBlock::new);
    public static final int NUM_LEVELS = 7;
    public static final int MIN_LEVEL = 0;
    public static final int MAX_LEVEL = 7;
    public static final IntegerProperty LEVEL = IntegerProperty.create("level", 0, 7);
    private static final VoxelShape RAYCAST_SHAPE = Shapes.block();
    private static final VoxelShape[] LEVEL_TO_COLLISION_SHAPE = Util.make(
            new VoxelShape[9],
            shapes -> {
                for (int i = 0; i < 8; i++) {
                    shapes[i] = Shapes.join(
                            RAYCAST_SHAPE, Block.box(2.0, (double)Math.max(2, 1 + i * 2), 2.0, 14.0, 16.0, 14.0), BooleanOp.ONLY_FIRST
                    );
                }

                shapes[8] = shapes[7];
            }
    );

    @Override
    public MapCodec<TroughBlock> codec() {
        return CODEC;
    }

    public TroughBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(LEVEL, 0));
    }

    public static void playEffects(LevelAccessor world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos);
        double d = blockState.getShape(world, pos).max(Direction.Axis.Y, 0.5, 0.5) + 0.03125;
        RandomSource random = world.getRandom();

        for (int i = 0; i < 10; i++) {
            double g = random.nextGaussian() * 0.02;
            double h = random.nextGaussian() * 0.02;
            double j = random.nextGaussian() * 0.02;
            world.addParticle(
                    ParticleTypes.COMPOSTER,
                    (double)pos.getX() + 0.13125F + 0.7375F * (double)random.nextFloat(),
                    (double)pos.getY() + d + (double)random.nextFloat() * (1.0 - d),
                    (double)pos.getZ() + 0.13125F + 0.7375F * (double)random.nextFloat(),
                    g,
                    h,
                    j
            );
        }
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return LEVEL_TO_COLLISION_SHAPE[state.getValue(LEVEL)];
    }

    @Override
    protected VoxelShape getInteractionShape(BlockState state, BlockGetter world, BlockPos pos) {
        return RAYCAST_SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return LEVEL_TO_COLLISION_SHAPE[0];
    }

    @Override
    protected void onPlace(BlockState state, Level world, BlockPos pos, BlockState oldState, boolean notify) {
        if (state.getValue(LEVEL) == 7) {
            world.scheduleTick(pos, state.getBlock(), 20);
        }
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        int i = state.getValue(LEVEL);
        if (stack.is(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "trough_feed")))) {
            if (i < 7 && !world.isClientSide()) {
                BlockState blockState = addToTrough(player, state, world, pos, stack);
                player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
                stack.consume(1, player);
            }

            return InteractionResult.SUCCESS_SERVER;
        } else {
            return super.useItemOn(stack, state, world, pos, player, hand, hit);
        }
    }

    static BlockState addToTrough(@Nullable Entity user, BlockState state, LevelAccessor world, BlockPos pos, ItemStack stack) {
        int i = state.getValue(LEVEL);
        if (!stack.is(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "trough_feed")))) {
            return state;
        } else {
            int j = i + 1;
            BlockState blockState = state.setValue(LEVEL, j);
            world.playSound(null, pos, TROUGH_FILL, SoundSource.BLOCKS);
            world.setBlock(pos, blockState, Block.UPDATE_ALL);
            world.levelEvent(LevelEvent.COMPOSTER_FILL, pos, state != blockState ? 1 : 0);
            world.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(user, blockState));

            return blockState;
        }
    }

    public static BlockState consumeTroughStack(BlockState state) {
        int current_level = state.getValue(LEVEL);
        if (current_level > 0) {
            return state.setValue(LEVEL, current_level - 1);
        } else {
            return state;
        }
    }

    public <T extends Entity> boolean growAnimals(ServerLevel world, BlockPos pos) {
        boolean i = false;
        for (Animal entity : world.getEntities(
                EntityTypeTest.forClass(Animal.class),
                new AABB(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1)
                        .inflate(3.0F),
                EntitySelector.LIVING_ENTITY_STILL_ALIVE)
        ) {
            if (entity.getAge() < 0) {
                entity.setAge(entity.getAge() + 600);
                i = true;
            }
            if (entity.getMaxHealth() != entity.getHealth()) {
                entity.heal(3F);
                i = true;
            }
        }
        return i;
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos, Direction direction) {
        return (Integer)state.getValue(LEVEL);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LEVEL);
    }

    @Override
    protected boolean isPathfindable(BlockState state, PathComputationType type) {
        return false;
    }

    @Override
    public WorldlyContainer getContainer(BlockState state, LevelAccessor world, BlockPos pos) {
        int i = state.getValue(LEVEL);
        return i < 7 ? new TroughInventory(state, world, pos) : new DummyInventory();
    }

    static class TroughInventory extends SimpleContainer implements WorldlyContainer {
        private final BlockState state;
        private final LevelAccessor world;
        private final BlockPos pos;
        private boolean dirty;

        public TroughInventory(BlockState state, LevelAccessor world, BlockPos pos) {
            super(1);
            this.state = state;
            this.world = world;
            this.pos = pos;
        }

        @Override
        public int getMaxStackSize() {
            return 1;
        }

        @Override
        public int[] getSlotsForFace(Direction side) {
            return side == Direction.UP ? new int[]{0} : new int[0];
        }

        @Override
        public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction dir) {
            return !this.dirty && dir == Direction.UP && stack.is(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "trough_feed")));
        }

        @Override
        public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction dir) {
            return false;
        }

        @Override
        public void setChanged() {
            ItemStack itemStack = this.getItem(0);
            if (!itemStack.isEmpty()) {
                this.dirty = true;
                BlockState blockState = TroughBlock.addToTrough(null, this.state, this.world, this.pos, itemStack);
                this.removeItemNoUpdate(0);
            }
        }
    }

    static class DummyInventory extends SimpleContainer implements WorldlyContainer {
        public DummyInventory() {
            super(0);
        }

        @Override
        public int[] getSlotsForFace(Direction side) {
            return new int[0];
        }

        @Override
        public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction dir) {
            return false;
        }

        @Override
        public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction dir) {
            return false;
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(LEVEL) > 0) {
            if (growAnimals(world, pos)) {
                world.playSound(null, pos, TROUGH_CONSUME, SoundSource.BLOCKS);
                world.setBlock(pos, consumeTroughStack(state), Block.UPDATE_ALL);
            }
        }
    }
}
