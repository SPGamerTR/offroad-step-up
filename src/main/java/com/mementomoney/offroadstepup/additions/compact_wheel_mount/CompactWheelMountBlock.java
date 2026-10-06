package com.mementomoney.offroadstepup.additions.compact_wheel_mount;

import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import com.simibubi.create.AllShapes;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.createmod.catnip.math.VoxelShaper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CompactWheelMountBlock extends WheelMountBlock {

    public CompactWheelMountBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntityType<? extends WheelMountBlockEntity> getBlockEntityType() {
        return BlockEntitiesRegister.COMPACT_WHEEL_MOUNT.get();
    }

    @Override
    public Class<WheelMountBlockEntity> getBlockEntityClass() {
        return WheelMountBlockEntity.class;
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        VoxelShaper voxelShaper = AllShapes.STEP_TOP;
        return voxelShaper.get(pState.getValue(HORIZONTAL_FACING).getOpposite());
    }
}