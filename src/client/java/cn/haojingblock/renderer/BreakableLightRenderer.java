package cn.haojingblock.renderer;

import cn.haojingblock.block.BreakableLightBlockEntity;
import cn.haojingblock.registry.ModBlocks;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

public class BreakableLightRenderer implements BlockEntityRenderer<BreakableLightBlockEntity, BreakableLightRenderState> {
    private static final ItemStack RENDER_STACK = new ItemStack(ModBlocks.BREAKABLE_LIGHT_BLOCK);

    public BreakableLightRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public BreakableLightRenderState createRenderState() {
        return new BreakableLightRenderState();
    }

    @Override
    public void extractRenderState(@NonNull BreakableLightBlockEntity blockEntity,
                                   @NonNull BreakableLightRenderState state,
                                   float tickProgress,
                                   @NonNull Vec3 cameraPos,
                                   @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, tickProgress, cameraPos, crumblingOverlay);

        var player = Minecraft.getInstance().player;
        state.visible = player != null && ((player.getMainHandItem().is(ModBlocks.BREAKABLE_LIGHT_BLOCK.asItem())
                || player.getOffhandItem().is(ModBlocks.BREAKABLE_LIGHT_BLOCK.asItem()))
                || player.gameMode() == GameType.SPECTATOR);
    }

    @Override
    public void submit(@NonNull BreakableLightRenderState state,
                       @NonNull PoseStack matrices,
                       @NonNull SubmitNodeCollector queue,
                       @NonNull CameraRenderState cameraState) {
        if (!state.visible) {
            return;
        }

        ItemStackRenderState itemState = new ItemStackRenderState();
        Minecraft.getInstance().getItemModelResolver().updateForTopItem(
                itemState, RENDER_STACK, ItemDisplayContext.FIXED, null, null, 0
        );

        matrices.pushPose();
        matrices.translate(0.5, 0.5, 0.5);
        matrices.mulPose(cameraState.orientation);
        matrices.mulPose(Axis.YP.rotationDegrees(180));
        matrices.scale(0.9f, 0.9f, 0.9f);
        matrices.translate(0, 0, 0);
        itemState.submit(matrices, queue, LightTexture.FULL_BRIGHT, 0, 0);
        matrices.popPose();
    }
}