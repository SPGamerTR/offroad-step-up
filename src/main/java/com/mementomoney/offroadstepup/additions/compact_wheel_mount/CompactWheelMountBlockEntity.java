package com.mementomoney.offroadstepup.additions.compact_wheel_mount;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CompactWheelMountBlockEntity extends WheelMountBlockEntity {
    public CompactWheelMountBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    private double chasingYaw, lastChasingYaw;

    private int clientSteeringSignal;
    protected int clientSteeringSignalLeft;
    protected int clientSteeringSignalRight;

    @Override
    protected double getLerpedYaw(final double partialTick) {
        return Mth.lerp(partialTick, this.lastChasingYaw, this.chasingYaw);
    }


    public int getClientSteeringSignalLeft() {
        return clientSteeringSignalLeft;
    }
    public int getClientSteeringSignalRight() {
        return clientSteeringSignalRight;
    }
}
