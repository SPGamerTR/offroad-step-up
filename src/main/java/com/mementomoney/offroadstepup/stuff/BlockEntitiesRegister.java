package com.mementomoney.offroadstepup.stuff;

//import com.mementomoney.offroadstepup.additions.automobile_transmission.AutomobileTransmissionBlockEntity;
import com.mementomoney.offroadstepup.additions.centered_wheel_mount.CenteredWheelMountBlockEntity;
import com.mementomoney.offroadstepup.additions.centered_wheel_mount.CenteredWheelMountRenderer;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountBlockEntity;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountRenderer;
import com.mementomoney.offroadstepup.additions.lateral_wheel_mount.LateralWheelMountBlockEntity;
import com.mementomoney.offroadstepup.additions.lateral_wheel_mount.LateralWheelMountRenderer;
//import com.simibubi.create.content.fluids.pipes.FluidPipeBlockEntity;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

import static com.mementomoney.offroadstepup.CreateOffroadStepUp.REGISTRATE;

public class BlockEntitiesRegister {

    public static final BlockEntityEntry<CompactWheelMountBlockEntity> COMPACT_WHEEL_MOUNT =
            REGISTRATE.blockEntity("compact_wheel_mount", CompactWheelMountBlockEntity::new)
                    .validBlock(BlocksRegister.COMPACT_WHEEL_MOUNT_BLOCK)
                    .renderer(() -> CompactWheelMountRenderer::new)
                    .register();

    public static final BlockEntityEntry<LateralWheelMountBlockEntity> LATERAL_WHEEL_MOUNT =
            REGISTRATE.blockEntity("lateral_wheel_mount", LateralWheelMountBlockEntity::new)
                    .validBlock(BlocksRegister.LATERAL_WHEEL_MOUNT_BLOCK::get)
                    .renderer(() -> LateralWheelMountRenderer::new)
                    .register();

//    public static final BlockEntityEntry<FluidPipeBlockEntity> FUEL_LINE =
//            REGISTRATE.blockEntity("fuel_line", FluidPipeBlockEntity::new)
//                .validBlock(BlocksRegister.FUEL_LINE_BLOCK)
//                .register();

//    public static final BlockEntityEntry<AutomobileTransmissionBlockEntity> AUTOMOBILE_TRANSMISSION =
//            REGISTRATE.blockEntity("automobile_transmission", AutomobileTransmissionBlockEntity::new)
//                    .validBlock(BlocksRegister.AUTOMOBILE_TRANSMISSION_BLOCK)
//                    .register();

    //Experimental
    public static final BlockEntityEntry<CenteredWheelMountBlockEntity> CENTERED_WHEEL_MOUNT =
            REGISTRATE.blockEntity("centered_wheel_mount", CenteredWheelMountBlockEntity::new)
                    .validBlock(BlocksRegister.CENTERED_WHEEL_MOUNT_BLOCK::get)
                    .renderer(() -> CenteredWheelMountRenderer::new)
                    .register();

    public static void register() {}
}
