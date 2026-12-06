package cn.haojingblock.registry;

import cn.haojingblock.HaojingBlockExpansion;
import cn.haojingblock.block.BreakableLightBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static void initialize() {}

    public static final BreakableLightBlock BREAKABLE_LIGHT_BLOCK = register(
            "breakable_light",
            BreakableLightBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(-1F, 3_600_000.0F)
                    .sound(SoundType.AMETHYST)
                    .lightLevel(state -> 15)
                    .noOcclusion(),
            new Item.Properties()
                    .useBlockDescriptionPrefix()
                    .component(DataComponents.RARITY, Rarity.EPIC)
    );

    public static final Block TEST_BLOCK = register(
            "test_block",
            Block::new,
            BlockBehaviour.Properties.of()
                    .strength(-1F, 3_600_000.0F)
                    .sound(SoundType.ANVIL)
    );

    private static <T extends Block> T register(String name,
                                                Function<BlockBehaviour.Properties, T> blockFactory,
                                                BlockBehaviour.Properties blockSettings,
                                                Item.Properties itemSettings) {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        T block = blockFactory.apply(blockSettings.setId(blockKey));
        if (itemSettings!=null) {
            ResourceKey<Item> itemKey = keyOfItem(name);
            itemSettings.setId(itemKey);
            BlockItem blockItem = new BlockItem(block, itemSettings);
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }
        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static <T extends Block> T register(String name,
                                                Function<BlockBehaviour.Properties, T> blockFactory,
                                                BlockBehaviour.Properties blockSettings) {
        return register(name,blockFactory,blockSettings,null);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(
                Registries.BLOCK,
                HaojingBlockExpansion.id(name)
        );
    }
    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                HaojingBlockExpansion.id(name)
        );
    }
}
