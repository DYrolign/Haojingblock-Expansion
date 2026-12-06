package cn.haojingblock;

import cn.haojingblock.registry.ModBlockEntities;
import cn.haojingblock.renderer.BreakableLightRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class HaojingBlockExpansionClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRenderers.register(ModBlockEntities.BREAKABLE_LIGHT, BreakableLightRenderer::new);
    }
}