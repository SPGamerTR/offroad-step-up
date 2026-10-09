package com.mementomoney.offroadstepup.additions.centered_wheel_mount;

import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import com.simibubi.create.AllShapes;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.createmod.catnip.math.VoxelShaper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CenteredWheelMountBlock extends WheelMountBlock {

    public CenteredWheelMountBlock(Properties properties) {
        super(properties);
    }



    @Override
    public BlockEntityType<? extends WheelMountBlockEntity> getBlockEntityType() {
        return BlockEntitiesRegister.CENTERED_WHEEL_MOUNT.get();
    }

    @Override
    public Class<WheelMountBlockEntity> getBlockEntityClass() {
        return WheelMountBlockEntity.class;
    }

    @Override
    public VoxelShape getShape(final BlockState pState, final BlockGetter pLevel, final BlockPos pPos, final CollisionContext ctx) {
        return Block.box(0.0, 8.0, 0.0, 16.0, 16.0, 16.0); //Top slab hitbox
    }
}