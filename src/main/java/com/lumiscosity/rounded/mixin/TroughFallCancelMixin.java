package com.lumiscosity.rounded.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static com.lumiscosity.rounded.blocks.RegisterBlocks.TROUGH;
import static com.lumiscosity.rounded.blocks.TroughBlock.LEVEL;
import static com.lumiscosity.rounded.misc.RegisterSounds.TROUGH_RUSTLE;

@Mixin(Entity.class)
public class TroughFallCancelMixin {

    @WrapOperation(
            method = "checkFallDamage",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;fallOn(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;D)V")
    )
    private void troughFallCancel(Block block, Level world, BlockState state, BlockPos pos, Entity entity, double fallDistance, Operation<Void> original) {
        BlockPos calc = new BlockPos(pos.getX(), pos.getY() + 1, pos.getZ());
        if (world.getBlockState(calc).is(TROUGH)) {
            if (world.getBlockState(calc).getValue(LEVEL) > 0) {
                world.playSound(null, calc, TROUGH_RUSTLE, SoundSource.BLOCKS);
            }
            if (world.getBlockState(calc).getValue(LEVEL) == 7) {
                original.call(block, world, state, pos, entity, fallDistance * 0.2F);
            } else {
                original.call(block, world, state, pos, entity, fallDistance);
            }
        } else {
            original.call(block, world, state, pos, entity, fallDistance);
        }
    }

}

