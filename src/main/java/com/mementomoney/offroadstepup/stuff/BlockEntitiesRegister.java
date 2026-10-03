package com.mementomoney.offroadstepup.stuff;

import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountBlockEntity;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountRenderer;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountRenderer;

import static com.mementomoney.offroadstepup.CreateOffroadStepUp.REGISTRATE;

public class BlockEntitiesRegister {

    public static final BlockEntityEntry<CompactWheelMountBlockEntity> COMPACT_WHEEL_MOUNT =
            REGISTRATE.blockEntity("compact_wheel_mount", CompactWheelMountBlockEntity::new)
                    .validBlock(BlocksRegister.COMPACT_WHEEL_MOUNT_BLOCK)
                    .renderer(() -> CompactWheelMountRenderer::new)
                    .register();

    public static void register() {}
}
