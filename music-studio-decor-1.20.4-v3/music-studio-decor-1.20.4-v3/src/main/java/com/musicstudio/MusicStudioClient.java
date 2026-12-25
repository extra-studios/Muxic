package com.musicstudio;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class MusicStudioClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(MusicStudio.SEAT, NoopRenderer::new);
        for (String name : new String[]{"booth_glass", "soundproof_door"}) {
            BlockRenderLayerMap.INSTANCE.putBlock(
                    BuiltInRegistries.BLOCK.get(new ResourceLocation(MusicStudio.MOD_ID, name)), RenderType.cutout());
        }
    }
}
