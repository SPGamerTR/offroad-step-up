package com.mementomoney.offroadstepup.additions.compact_wheel_mount;

import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class CompactWheelMountBlock extends WheelMountBlock {

    public CompactWheelMountBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntityType<? extends WheelMountBlockEntity> getBlockEntityType() {
        // Point to your registered BlockEntityType instead of Offroad's
        return BlockEntitiesRegister.COMPACT_WHEEL_MOUNT.get();
    }

    @Override
    public Class<WheelMountBlockEntity> getBlockEntityClass() {
        return WheelMountBlockEntity.class;
    }
}