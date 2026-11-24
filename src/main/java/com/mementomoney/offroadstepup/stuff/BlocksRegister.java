package com.mementomoney.offroadstepup.stuff;


import com.mementomoney.offroadstepup.additions.centered_wheel_mount.CenteredWheelMountBlock;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountBlock;
import com.mementomoney.offroadstepup.additions.lateral_wheel_mount.LateralWheelMountBlock;
import com.simibubi.create.content.contraptions.actors.roller.RollerBlockItem;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.SharedProperties;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.material.MapColor;

import com.tterrag.registrate.util.entry.BlockEntry;

import static com.mementomoney.offroadstepup.CreateOffroadStepUp.REGISTRATE;
import static com.simibubi.create.foundation.data.ModelGen.customItemModel;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;

public class BlocksRegister {

    public static final BlockEntry<CompactWheelMountBlock> COMPACT_WHEEL_MOUNT_BLOCK =
            REGISTRATE.block("compact_wheel_mount", CompactWheelMountBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .isRedstoneConductor((state, level, pos) -> false))
                    .transform(axeOrPickaxe())
                    .addLayer(() -> RenderType::cutoutMipped)
                    .blockstate(BlockStateGen.horizontalBlockProvider(true))
                    //.transform(OffroadStress.setImpact(16.0))
                    .item(RollerBlockItem::new)
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<LateralWheelMountBlock> LATERAL_WHEEL_MOUNT_BLOCK =
            REGISTRATE.block("lateral_wheel_mount", LateralWheelMountBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .isRedstoneConductor((state, level, pos) -> false))
                    .transform(axeOrPickaxe())
                    .addLayer(() -> RenderType::cutoutMipped)
                    .blockstate(BlockStateGen.horizontalBlockProvider(true))
                    .item(RollerBlockItem::new)
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<CenteredWheelMountBlock> CENTERED_WHEEL_MOUNT_BLOCK =
            REGISTRATE.block("centered_wheel_mount", CenteredWheelMountBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .isRedstoneConductor((state, level, pos) -> false))
                    .transform(axeOrPickaxe())
                    .addLayer(() -> RenderType::cutoutMipped)
                    .blockstate(BlockStateGen.horizontalBlockProvider(true))
                    .item(RollerBlockItem::new)
                    .transform(customItemModel())
                    .register();

    //Experimental


    public static void register() {}
}
