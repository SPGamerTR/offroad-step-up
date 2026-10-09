package com.mementomoney.offroadstepup.mixin;

import com.mementomoney.offroadstepup.additions.centered_wheel_mount.CenteredWheelMountBlockEntity;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountBlockEntity;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(value = WheelMountBlockEntity.class, remap = false)
public abstract class CenteredWheelMountReposMixin {

    @ModifyVariable(
            method = "computeMaxExtensionToTerrain",
            at = @At(value = "STORE"),
            name = "wheelPosCenter",
            remap = false
    )
    private Vec3 redirectRaycastOrigin(Vec3 wheelPosCenter) {
        if ((Object) this instanceof CenteredWheelMountBlockEntity be) {
            ItemStack heldTire = be.getHeldItem();
            final double tireRadius = (heldTire.get(OffroadDataComponents.TIRE) != null) ? heldTire.get(OffroadDataComponents.TIRE).radius() : 0.0;

            return Vec3.atCenterOf(be.getBlockPos()).add(0.0f,-(tireRadius / 2),0.0f);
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
        if ((Object) this instanceof CenteredWheelMountBlockEntity be) {
            ItemStack heldTire = be.getHeldItem();
            final double tireRadius = (heldTire.get(OffroadDataComponents.TIRE) != null) ? heldTire.get(OffroadDataComponents.TIRE).radius() : 0.0;

            return Vec3.atCenterOf(be.getBlockPos()).add(0.0f,-(tireRadius / 2),0.0f);
        }
        return localPos;
    }
}
