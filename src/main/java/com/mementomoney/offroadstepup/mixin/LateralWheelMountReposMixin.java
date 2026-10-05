package com.mementomoney.offroadstepup.mixin;

import com.mementomoney.offroadstepup.additions.lateral_wheel_mount.LateralWheelMountBlockEntity;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;


@Mixin(value = WheelMountBlockEntity.class, remap = false)
public abstract class LateralWheelMountReposMixin {

    @ModifyVariable(
            method = "computeMaxExtensionToTerrain",
            at = @At(value = "STORE"),
            name = "wheelPosCenter",
            remap = false
    )
    private Vec3 redirectRaycastOrigin(Vec3 wheelPosCenter) {
        if ((Object) this instanceof LateralWheelMountBlockEntity be) {
            return Vec3.atCenterOf(be.getBlockPos()).add(0.0f,0.0f,-0.02f);
        }
        return wheelPosCenter;
    }
    @ModifyVariable(
            method = "sable$physicsTick",
            at = @At(value = "STORE"),
            name = "localPos",
            remap = false
    )
    private Vec3 redirectForceApplicationPoint(Vec3 localPos) {
        if ((Object) this instanceof LateralWheelMountBlockEntity be) {
            return Vec3.atCenterOf(be.getBlockPos()).add(0.0f,0.0f,0.0f);
        }
        return localPos;
    }
}
