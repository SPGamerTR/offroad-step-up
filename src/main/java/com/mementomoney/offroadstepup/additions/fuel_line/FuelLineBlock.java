package com.mementomoney.offroadstepup.additions.fuel_line;

import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import com.simibubi.create.content.fluids.pipes.FluidPipeBlock;
import com.simibubi.create.content.fluids.pipes.FluidPipeBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;

public class FuelLineBlock extends FluidPipeBlock {
    public FuelLineBlock(Properties properties) {
        super(properties);
    }

//    @Override
//    public ItemInteractionResult tryEncase(BlockState state, Level level, BlockPos pos, ItemStack heldItem, Player player, InteractionHand hand, BlockHitResult ray) {
//        return ItemInteractionResult.FAIL;
//    }

//    @Override
//    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
//        builder.add(NORTH, EAST, SOUTH, WEST, UP, DOWN, BlockStateProperties.WATERLOGGED); //I think I need to remove up and down
//        super.createBlockStateDefinition(builder);
//    }

//    @Override
//    public BlockEntityType<? extends FluidPipeBlockEntity> getBlockEntityType() {
//        return BlockEntitiesRegister.FUEL_LINE.get(); // Your mod's registered BlockEntityType
//    }
//
//    @Override
//    public Class<FluidPipeBlockEntity> getBlockEntityClass() {
//        return FluidPipeBlockEntity.class;
//    }

}
