package com.lumiscosity.rounded;

import com.lumiscosity.rounded.blocks.RegisterBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.RenderLayer;

public class RoundedClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.putBlock(RegisterBlocks.LUSTERSHROOM_PLANT, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(RegisterBlocks.DEAD_BLADDERWRACK, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(RegisterBlocks.BLADDERWRACK, BlockRenderLayer.CUTOUT);
	}
}