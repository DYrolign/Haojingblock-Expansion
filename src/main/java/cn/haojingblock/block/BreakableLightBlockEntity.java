package cn.haojingblock.block;

import cn.haojingblock.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BreakableLightBlockEntity extends BlockEntity {
    public BreakableLightBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.BREAKABLE_LIGHT, pos, state);
    }
}