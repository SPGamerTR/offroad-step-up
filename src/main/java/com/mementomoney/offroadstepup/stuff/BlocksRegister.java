package com.mementomoney.offroadstepup.stuff;


//import com.mementomoney.offroadstepup.additions.automobile_transmission.AutomobileTransmissionBlock;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountBlock;
//import com.mementomoney.offroadstepup.additions.fuel_line.FuelLineBlock;
import com.mementomoney.offroadstepup.additions.lateral_wheel_mount.LateralWheelMountBlock;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.contraptions.actors.roller.RollerBlockItem;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.SharedProperties;
import dev.simulated_team.simulated.Simulated;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

import com.tterrag.registrate.util.entry.BlockEntry;

import static com.mementomoney.offroadstepup.CreateOffroadStepUp.REGISTRATE;
import static com.simibubi.create.foundation.data.ModelGen.customItemModel;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;
import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;

public class BlocksRegister {

    public static final BlockEntry<CompactWheelMountBlock> COMPACT_WHEEL_MOUNT_BLOCK =
            REGISTRATE.block("compact_wheel_mount", CompactWheelMountBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .isRedstoneConductor((state, level, pos) -> false))
                    .transform(axeOrPickaxe())
                    .addLayer(() -> RenderType::cutoutMipped)
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .blockstate(BlockStateGen.horizontalBlockProvider(true))
                    .item(RollerBlockItem::new)
                    .transform(customItemModel())
                    .register();

//    public static final BlockEntry<FuelLineBlock> FUEL_LINE_BLOCK =
//            REGISTRATE.block("fuel_line", FuelLineBlock::new)
//                    .initialProperties(SharedProperties::copperMetal)
//                    .properties(p -> p.forceSolidOff().sound(SoundType.METAL))
//                    .transform(pickaxeOnly())
//                    //.blockstate(BlockStateGen.pipe())
//                    //.onRegister(REGISTRATE.blockModel(() -> PipeAttachmentModel::withAO))
//                    .item()
//                    .transform(customItemModel())
//                    .register();

//    public static final BlockEntry<AutomobileTransmissionBlock> AUTOMOBILE_TRANSMISSION_BLOCK =
//            REGISTRATE.block("automobile_transmission", AutomobileTransmissionBlock::new)
//                    .initialProperties(SharedProperties::stone)
//                    .properties((p) -> p.noOcclusion()
//                            .isRedstoneConductor(BlocksRegister::never))
//                    .addLayer(() -> RenderType::cutoutMipped)
//                    .blockstate((c, p) -> BlockStateGen.axisBlock(c, p, s -> {
//                        String suffix = s.getValue(AutomobileTransmissionBlock.POWERED) ? "_on" : "";
//                        ResourceLocation path = Simulated.path("block/" + c.getName() + "/block" + suffix);
//                        return p.models().getExistingFile(path);
//                    }))
//                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
//                    .tag(BlockTags.MINEABLE_WITH_PICKAXE)
//                    .tag(BlockTags.MINEABLE_WITH_AXE)
//                    .item()
//                    .transform(customItemModel())
//                    .register();

    //Experimental
    public static final BlockEntry<LateralWheelMountBlock> LATERAL_WHEEL_MOUNT_BLOCK =
            REGISTRATE.block("lateral_wheel_mount", LateralWheelMountBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .isRedstoneConductor((state, level, pos) -> false))
                    .transform(axeOrPickaxe())
                    .addLayer(() -> RenderType::cutoutMipped)
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .blockstate(BlockStateGen.horizontalBlockProvider(true))
                    .item(RollerBlockItem::new)
                    .transform(customItemModel())
                    .register();

    private static Boolean never(final BlockState state, final BlockGetter blockGetter, final BlockPos pos) {
        return false;
    }

    public static void register() {}
}
