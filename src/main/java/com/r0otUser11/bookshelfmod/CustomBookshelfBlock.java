package com.r0otUser11.bookshelfmod;


import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class CustomBookshelfBlock extends Block {
    public static final IntegerProperty VARIANT = IntegerProperty.create("variant", 0, 9);

    public CustomBookshelfBlock(Properties properties) {
        super(properties.lightLevel(state -> state.getValue(VARIANT) == 9 ? 10 : 0));
        this.registerDefaultState(this.stateDefinition.any().setValue(VARIANT, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(VARIANT);
    }
}