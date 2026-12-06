package cn.haojingblock.registry;

import cn.haojingblock.HaojingBlockExpansion;
import cn.haojingblock.block.BreakableLightBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {

    public static final BlockEntityType<BreakableLightBlockEntity> BREAKABLE_LIGHT =
            Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    HaojingBlockExpansion.id("breakable_light"),
                    FabricBlockEntityTypeBuilder.create(
                            BreakableLightBlockEntity::new,
                            ModBlocks.BREAKABLE_LIGHT_BLOCK
                    ).build()
            );

    public static void initialize() {}
}