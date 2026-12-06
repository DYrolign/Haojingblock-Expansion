package cn.haojingblock.datagen;

import cn.haojingblock.registry.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.level.block.Blocks;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModels) {
        blockModels.createParticleOnlyBlockModel(
                ModBlocks.BREAKABLE_LIGHT_BLOCK,
                Blocks.SEA_LANTERN
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModels) {
        // 为物品生成独立的平面模型，使用自己的纹理
        itemModels.generateFlatItem(
                ModBlocks.BREAKABLE_LIGHT_BLOCK.asItem(),
                ModelTemplates.FLAT_ITEM // 使用标准的平面物品模型模板
        );
    }

    @Override
    public String getName() {
        return "ModModelProvider";
    }
}