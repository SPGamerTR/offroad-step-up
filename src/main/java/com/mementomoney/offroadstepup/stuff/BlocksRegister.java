package com.mementomoney.offroadstepup.stuff;


import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountBlock;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.contraptions.actors.roller.RollerBlockItem;
import com.simibubi.create.content.kinetics.gauge.GaugeVisual;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import dev.ryanhcode.offroad.config.server.OffroadStress;
import dev.simulated_team.simulated.index.SimItems;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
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
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .blockstate(BlockStateGen.horizontalBlockProvider(true))
                    //.transform(OffroadStress.setImpact(16.0))
                    .item(RollerBlockItem::new)
                    .transform(customItemModel())
                    .recipe((c, p) -> ShapedRecipeBuilder.shaped(RecipeCategory.MISC, c.get(), 1)
                            .pattern("C")
                            .pattern("S")
                            .pattern("P")
                            .define('C', AllBlocks.ANDESITE_CASING)
                            .define('S', SimItems.SPRING)
                            .define('P', CommonMetal.IRON.plates)
                            .unlockedBy("has_ingredient", RegistrateRecipeProvider.has(AllBlocks.ANDESITE_CASING))
                            .save(p))
                    .simpleItem()
                    .register();



    public static void register() {}
}
