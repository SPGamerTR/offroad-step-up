package com.mementomoney.offroadstepup.additions.compact_wheel_mount;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.minecraft.core.BlockPos;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CompactWheelMountBlockEntity extends WheelMountBlockEntity {

    public int getClientSteeringSignalLeft() {
        return this.clientSteeringSignalLeft; // Reads the parent's actual synced value
    }

    public int getClientSteeringSignalRight() {
        return this.clientSteeringSignalRight; // Reads the parent's actual synced value
    }

    public CompactWheelMountBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public double getLerpedYaw(double partialTick) {
        return super.getLerpedYaw(partialTick);
    }

//    @Override
//    protected Block getStressConfigKey() {
//        return WHEEL_MOUNT.get();
//    }
}
