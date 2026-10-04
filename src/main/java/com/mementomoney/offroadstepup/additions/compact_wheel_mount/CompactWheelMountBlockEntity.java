package com.mementomoney.offroadstepup.additions.compact_wheel_mount;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.minecraft.core.BlockPos;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import static dev.ryanhcode.offroad.index.OffroadBlocks.WHEEL_MOUNT;

public class CompactWheelMountBlockEntity extends WheelMountBlockEntity {

    //
    public int getClientSteeringSignalLeft() {
        return this.clientSteeringSignalLeft;
    }
    public int getClientSteeringSignalRight() {
        return this.clientSteeringSignalRight;
    }
    //Don't delete these two

    public CompactWheelMountBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public double getLerpedYaw(double partialTick) {
        return super.getLerpedYaw(partialTick);
    }

    @Override
    protected Block getStressConfigKey() {
        return WHEEL_MOUNT.get();
    }


}
