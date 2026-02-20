package com.lumiscosity.rounded;

import com.lumiscosity.rounded.blocks.RegisterBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

public class RoundedClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.putBlock(RegisterBlocks.LUSTERSHROOM_PLANT, ChunkSectionLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(RegisterBlocks.DEAD_BLADDERWRACK, ChunkSectionLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(RegisterBlocks.BLADDERWRACK, ChunkSectionLayer.CUTOUT);
	}
}