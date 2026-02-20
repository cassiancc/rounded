package com.lumiscosity.rounded.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.lumiscosity.rounded.blocks.TroughBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ComposterBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ComposterBlock.class)
public class TroughEffectMixin {

	@WrapMethod(method = "handleFill")
	private static void processWorldEvent(Level world, BlockPos pos, boolean fill, Operation<Void> original) {
		if (world != null && world.getBlockState(pos).getBlock() instanceof TroughBlock) {
			TroughBlock.playEffects(world, pos);
		} else {
            original.call(world, pos, fill);
        }
	}
}