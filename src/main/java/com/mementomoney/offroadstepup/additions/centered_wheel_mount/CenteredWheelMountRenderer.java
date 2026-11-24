package com.mementomoney.offroadstepup.additions.centered_wheel_mount;

import com.mementomoney.offroadstepup.stuff.NarrowRoadsPartialModels;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import dev.ryanhcode.offroad.index.OffroadPartialModels;
import dev.simulated_team.simulated.util.SimColors;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2d;

public class CenteredWheelMountRenderer extends KineticBlockEntityRenderer<CenteredWheelMountBlockEntity> {
    public CenteredWheelMountRenderer(final BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected void renderSafe(final CenteredWheelMountBlockEntity be, final float partialTicks, final PoseStack ms, final MultiBufferSource buffer, final int light, final int overlay) {
        final BlockState state = this.getRenderedBlockState(be);
        final RenderType type = this.getRenderType(be, state);
        renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);

        FilteringRenderer.renderOnBlockEntity(be, partialTicks, ms, buffer, light, overlay);
        final VertexConsumer vb = buffer.getBuffer(RenderType.cutoutMipped());

        final Direction direction = be.getBlockState()
                .getValue(BlockStateProperties.HORIZONTAL_FACING)
                .getOpposite();
        final BlockState blockState = be.getBlockState();

        //Get inventory for the tire offset depending on radius
        final ItemStack heldTire = be.getHeldItem();
        final double tireRadius = (heldTire.get(OffroadDataComponents.TIRE) != null) ? heldTire.get(OffroadDataComponents.TIRE).radius() : 0.0;

        final SuperByteBuffer diodeLeft = CachedBuffers.partial(OffroadPartialModels.DIODE_LEFT, blockState);
        final SuperByteBuffer diodeRight = CachedBuffers.partial(OffroadPartialModels.DIODE_RIGHT, blockState);
        //final SuperByteBuffer teleOuter = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_TELE_OUTER, blockState);
        //final SuperByteBuffer teleInner = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_TELE_INNER, blockState);
        //final SuperByteBuffer teleMount = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_TELE_MOUNT, blockState);
        final SuperByteBuffer springTop = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_SPRING_UPPER, blockState);
        final SuperByteBuffer springBottom = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_SPRING_LOWER, blockState);
        final SuperByteBuffer springMiddle = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_SPRING_MIDDLE, blockState);
        final SuperByteBuffer springTop2 = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_SPRING_UPPER, blockState);
        final SuperByteBuffer springBottom2 = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_SPRING_LOWER, blockState);
        final SuperByteBuffer springMiddle2 = CachedBuffers.partial(NarrowRoadsPartialModels.COMPACT_SPRING_MIDDLE, blockState);

        //final double wheelPivotOffsetHor = -5.0 / 16.0; //Wheel in and out. OR NOT!!! It offsets the tele now, idk man I can't understand this :=(
        final double springWheelPivotOffsetHor = 12.0 / 16.0;
        final double springWheelPivotOffsetVer = -2.0 / 16.0;

        final double springWheelPivotOffsetHor2 = 12.0 / 16.0;
        final double springWheelPivotOffsetVer2 = -2.0 / 16.0;

        final double horizontalWheelPosition = 6.0 / 16.0;
        final double verticalWheelPosition = (-be.getLerpedExtension(partialTicks)) - (tireRadius / 2);

        //final double teleMountHor = 4.0 / 16.0;
        //final double teleMountVer = -5.0 / 16.0;

        final double springMountHor = -6.0 / 16.0; //Spring straightening, decrease this for motorcycle wheel
        final double springMountVer = 7.0 / 16.0;

        final double springMountHor2 = -6.0 / 16.0; //Spring 2 straightening, decrease this for motorcycle wheel
        final double springMountVer2 = 7.0 / 16.0;

        //final double teleAngle = Math.atan2(verticalWheelPosition - teleMountVer + 2, horizontalWheelPosition - wheelPivotOffsetHor - teleMountHor);
        //final double teleDistance = new Vector2d((verticalWheelPosition - teleMountVer)+0.7, (horizontalWheelPosition - wheelPivotOffsetHor - teleMountHor)-1).length();

        final double springAngle = Math.atan2(verticalWheelPosition - springWheelPivotOffsetVer - springMountVer, horizontalWheelPosition - springWheelPivotOffsetHor - springMountHor);
        final double springDistance = new Vector2d(verticalWheelPosition - springWheelPivotOffsetVer - springMountVer, horizontalWheelPosition - springWheelPivotOffsetHor - springMountHor).length();

        final double springAngle2 = Math.atan2(verticalWheelPosition - springWheelPivotOffsetVer2 - springMountVer2, horizontalWheelPosition - springWheelPivotOffsetHor2 - springMountHor2);
        final double springDistance2 = new Vector2d(verticalWheelPosition - springWheelPivotOffsetVer2 - springMountVer2, horizontalWheelPosition - springWheelPivotOffsetHor2 - springMountHor2).length();

        ms.pushPose();
        TransformStack.of(ms)
                .center()
                .rotateYDegrees(AngleHelper.horizontalAngle(direction))
                .rotateXDegrees(AngleHelper.verticalAngle(direction))
                .uncenter();

        // wheel & telescope
        ms.pushPose();
        ms.pushPose();
        ms.translate(0.0, -8.5 / 16.0, 5.0 / 16.0); //Tele offset
        ms.translate(0.5, 0.5, 0.5);
        //ms.mulPose(Axis.XP.rotation((float) teleAngle));
        ms.translate(-0.5, -0.5, -0.5);
        //teleOuter.light(light).renderInto(ms, vb);
        //ms.translate(0.0, 0.0, -(teleDistance - 1.0));
        //teleInner.light(light).renderInto(ms, vb);
        ms.popPose();

        ms.pushPose();
        ms.translate(0.0, verticalWheelPosition, 0.0);

        ms.translate(0.5, 0.5, 0.5); //wheel AND mount offset
        ms.mulPose(Axis.YP.rotation((float) be.getLerpedYaw(partialTicks)));
        ms.translate(-0.7375, -0.5, 0.5); //wheel AND mount offset AGAIN

        //teleMount.light(light).renderInto(ms, vb);

        ms.translate(0.5, 0.5, 0.5); //wheel offset but don't use this unless toying around
        ms.translate(0.239, 0.0, -16.0 / 16.0f); //wheel offset but don't use this unless toying around

        final double signMultiplier = -be.getLerpedAngle(partialTicks)
                * (direction.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 1.0 : -1.0)
                * (direction.getAxis() == Direction.Axis.X ? 1.0 : -1.0);

        ms.mulPose(Axis.ZP.rotation((float) signMultiplier));

        final ItemStack itemStack = be.getHeldItem();
        final TireLike tireLike = itemStack.get(OffroadDataComponents.TIRE);
        if (tireLike != null) {
            final Vec3 rotation = tireLike.rotation();
            ms.mulPose(Axis.XP.rotation((float) Math.toRadians(rotation.x)));
            ms.mulPose(Axis.YP.rotation((float) Math.toRadians(rotation.y)));
            ms.mulPose(Axis.ZP.rotation((float) Math.toRadians(rotation.z)));

            if (tireLike.model().isPresent()) {
                final ResourceLocation model = tireLike.model().get();
                ms.translate(tireLike.offset().x, tireLike.offset().y, tireLike.offset().z);
                final SuperByteBuffer wheel = CachedBuffers.partial(PartialModel.of(model), state);
                wheel.light(light)
                        .translate(-0.5f, 0.0f, -0.5f)
                        .renderInto(ms, vb);
            } else {
                ms.translate(tireLike.offset().x, tireLike.offset().y, tireLike.offset().z);
                Minecraft.getInstance().getItemRenderer()
                        .renderStatic(
                                itemStack,
                                ItemDisplayContext.NONE,
                                light,
                                overlay,
                                ms,
                                buffer,
                                be.getLevel(),
                                0
                        );
            }
        }

        ms.popPose();

        ms.popPose();

        // springs
        ms.pushPose();

        //turn with wheel
        ms.translate(0.5, 0.5, 0.5);
        ms.mulPose(Axis.YP.rotation((float) be.getLerpedYaw(partialTicks) - Mth.HALF_PI));
        ms.translate(-0.5, -0.5, -0.5);

        ms.translate(0.9373, 0.5 + springMountVer, 0.937 - springMountHor);
        ms.mulPose(Axis.XP.rotation((float) springAngle + Mth.PI / 2.0f));
        ms.translate(-0.5, -0.5 - springMountVer, -0.5 + springMountHor);

        final float springExtension = (float) springDistance;
        final float springSpan = springExtension - 2.0f / 16.0f; // spring length

        springTop.light(light)
                .renderInto(ms, vb);
        springMiddle.light(light)
                .translate(0.0f, 13.0f / 16.0f, 0.0f)
                .scale(1.0f, springSpan / (14.0f / 16.0f), 1.0f)
                .translateBack(0.0f, 13.0f / 16.0f, 0.0f)
                .renderInto(ms, vb);
        springBottom.light(light)
                .translate(0.0, -(springSpan + -14.0 / 16.0), 0.0)
                .renderInto(ms, vb);

        ms.popPose();

        ms.pushPose();

        //turn with wheel
        ms.translate(0.5, 0.5, 0.5);
        ms.mulPose(Axis.YP.rotation((float) be.getLerpedYaw(partialTicks) - Mth.HALF_PI));
        ms.translate(-0.5, -0.5, -0.5);

        ms.translate(0.0625, 0.5 + springMountVer2, 0.937 - springMountHor2);
        ms.mulPose(Axis.XP.rotation((float) springAngle2 + Mth.PI / 2.0f));
        ms.translate(-0.5, -0.5 - springMountVer2, -0.5 + springMountHor2);

        final float springExtension2 = (float) springDistance2;
        final float springSpan2 = springExtension2 - 2.0f / 16.0f; // spring length

        springTop2.light(light)
                .renderInto(ms, vb);
        springMiddle2.light(light)
                .translate(0.0f, 13.0f / 16.0f, 0.0f)
                .scale(1.0f, springSpan2 / (14.0f / 16.0f), 1.0f)
                .translateBack(0.0f, 13.0f / 16.0f, 0.0f)
                .renderInto(ms, vb);
        springBottom2.light(light)
                .translate(0.0, -(springSpan2 + -14.0 / 16.0), 0.0)
                .renderInto(ms, vb);

        ms.popPose();

        diodeLeft.light(light)
                .translate(0.0f, 0.31f, -0.062f)
                .color(SimColors.redstone(be.getClientSteeringSignalLeft() / 15.0f))
                .renderInto(ms, vb);

        diodeRight.light(light)
                .translate(0.0f, 0.31f, -0.062f)
                .color(SimColors.redstone(be.getClientSteeringSignalRight() / 15.0f))
                .renderInto(ms, vb);
        ms.popPose();
    }

    @Override
    public int getViewDistance() {
        return 512;
    }

    @Override
    protected SuperByteBuffer getRotatedModel(final CenteredWheelMountBlockEntity te, final BlockState state) {
        return CachedBuffers.partialFacing(AllPartialModels.SHAFT_HALF, te.getBlockState(), te.getBlockState()
                .getValue(BlockStateProperties.HORIZONTAL_FACING).getOpposite());
    }


}