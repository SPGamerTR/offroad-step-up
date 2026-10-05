package com.mementomoney.offroadstepup.additions.lateral_wheel_mount;

import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraBlockPos;
import dev.simulated_team.simulated.util.extra_kinetics.ExtraKinetics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import static dev.ryanhcode.offroad.index.OffroadBlocks.WHEEL_MOUNT;

public class LateralWheelMountBlockEntity extends WheelMountBlockEntity implements ExtraKinetics {

    private final LateralShaftEntity extraEntity;

    public int getClientSteeringSignalLeft() {
        return this.clientSteeringSignalLeft;
    }
    public int getClientSteeringSignalRight() {
        return this.clientSteeringSignalRight;
    }

    public LateralWheelMountBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.extraEntity = new LateralShaftEntity(type, new ExtraBlockPos(pos), state, this);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.extraEntity != null) {
            this.extraEntity.tick();
        }
    }

    @Override
    public float propagateRotationTo(KineticBlockEntity target, BlockState stateFrom, BlockState stateTo, BlockPos diff, boolean connectedViaAxes, boolean connectedViaCogs) {
        if (target == this.extraEntity) {
            return 1.0f;
        }
        return super.propagateRotationTo(target, stateFrom, stateTo, diff, connectedViaAxes, connectedViaCogs);
    }

    @Override
    public @NotNull KineticBlockEntity getExtraKinetics() {
        return this.extraEntity;
    }

    @Override
    public boolean shouldConnectExtraKinetics() {
        return true;
    }

    @Override
    public String getExtraKineticsSaveName() {
        return "LateralShaft";
    }

    public double getLerpedYaw(double partialTick) {
        return super.getLerpedYaw(partialTick);
    }

    @Override
    protected Block getStressConfigKey() {
        return WHEEL_MOUNT.get();
    }

    /**
     * Companion KineticBlockEntity managing the lateral shaft connection point.
     */
    public static class LateralShaftEntity extends KineticBlockEntity implements ExtraKinetics.ExtraKineticsBlockEntity {

        private final KineticBlockEntity parentBlockEntity;

        public LateralShaftEntity(BlockEntityType<?> typeIn, ExtraBlockPos pos, BlockState state, KineticBlockEntity parentBlockEntity) {
            super(typeIn, pos, state);
            this.parentBlockEntity = parentBlockEntity;
        }

        @Override
        public float propagateRotationTo(KineticBlockEntity target, BlockState stateFrom, BlockState stateTo, BlockPos diff, boolean connectedViaAxes, boolean connectedViaCogs) {
            if (target == this.parentBlockEntity) {
                return 1.0f; // Transfer rotation back to the main wheel mount
            }
            return super.propagateRotationTo(target, stateFrom, stateTo, diff, connectedViaAxes, connectedViaCogs);
        }

        @Override
        protected boolean canPropagateDiagonally(IRotate block, BlockState state) {
            return false;
        }

        @Override
        public KineticBlockEntity getParentBlockEntity() {
            return this.parentBlockEntity;
        }
    }
}