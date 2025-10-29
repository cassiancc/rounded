package com.lumiscosity.rounded.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.lumiscosity.rounded.blocks.TroughBlock;
import net.minecraft.block.ComposterBlock;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ComposterBlock.class)
public class TroughEffectMixin {

	@WrapMethod(method = "playEffects")
	private static void processWorldEvent(World world, BlockPos pos, boolean fill, Operation<Void> original) {
		if (world != null && world.getBlockState(pos).getBlock() instanceof TroughBlock) {
			TroughBlock.playEffects(world, pos);
		} else {
            original.call(world, pos, fill);
        }
	}
}