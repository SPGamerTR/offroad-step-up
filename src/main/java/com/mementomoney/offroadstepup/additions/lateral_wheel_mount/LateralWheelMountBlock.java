package com.mementomoney.offroadstepup.additions.lateral_wheel_mount;

import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import com.simibubi.create.content.kinetics.base.IRotate;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class LateralWheelMountBlock extends WheelMountBlock implements ExtraKinetics.ExtraKineticsBlock {

    public static final IRotate LATERAL_SHAFT = new IRotate() {
        @Override
        public boolean hasShaftTowards(final LevelReader world, final BlockPos pos, final BlockState state, final Direction face) {
            Direction facing = state.getValue(HORIZONTAL_FACING);
            Direction.Axis sideAxis = (facing.getAxis() == Direction.Axis.X) ? Direction.Axis.Z : Direction.Axis.X;

            return face.getAxis() == sideAxis;
        }

        @Override
        public Direction.Axis getRotationAxis(final BlockState state) {
            Direction facing = state.getValue(HORIZONTAL_FACING);
            Direction.Axis sideAxis = (facing.getAxis() == Direction.Axis.X) ? Direction.Axis.Z : Direction.Axis.X;

            return sideAxis;
        }
    };

    public LateralWheelMountBlock(Properties properties) {
        super(properties);
    }

    @Override
    public IRotate getExtraKineticsRotationConfiguration() {
        return LATERAL_SHAFT;
    }

    @Override
    public BlockEntityType<? extends WheelMountBlockEntity> getBlockEntityType() {
        return BlockEntitiesRegister.LATERAL_WHEEL_MOUNT.get();
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<WheelMountBlockEntity> getBlockEntityClass() {
        return (Class<WheelMountBlockEntity>) (Class<?>) LateralWheelMountBlockEntity.class;
    }
}