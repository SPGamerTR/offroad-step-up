package com.mementomoney.offroadstepup.additions.centered_wheel_mount;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static dev.ryanhcode.offroad.index.OffroadBlocks.WHEEL_MOUNT;

public class CenteredWheelMountBlockEntity extends WheelMountBlockEntity {

    //
    public int getClientSteeringSignalLeft() {
        return this.clientSteeringSignalLeft;
    }
    public int getClientSteeringSignalRight() {
        return this.clientSteeringSignalRight;
    }
    //Don't delete these two

    public CenteredWheelMountBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        try {
            java.lang.reflect.Field chasingYaw = WheelMountBlockEntity.class.getDeclaredField("chasingYaw");
            chasingYaw.setAccessible(true);
            chasingYaw.setDouble(this, Math.PI / 2.0);

            java.lang.reflect.Field lastChasingYaw = WheelMountBlockEntity.class.getDeclaredField("lastChasingYaw");
            lastChasingYaw.setAccessible(true);
            lastChasingYaw.setDouble(this, Math.PI / 2.0);
        } catch (Exception ignored) {}
    }

    public double getLerpedYaw(double partialTick) {
        return super.getLerpedYaw(partialTick);
    }

    @Override
    protected double computeYaw() {
        return super.computeYaw() + (Math.PI / 2.0);
    }

    @Override
    protected Block getStressConfigKey() {
        return WHEEL_MOUNT.get();
    }


}
