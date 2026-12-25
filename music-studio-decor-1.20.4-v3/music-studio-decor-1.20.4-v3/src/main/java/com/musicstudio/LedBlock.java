package com.musicstudio;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/** An LED strip. Right-click to change between red, blue and purple. */
public class LedBlock extends StudioBlock {
    public static final IntegerProperty COLOR = IntegerProperty.create("color", 0, 2);

    public LedBlock(Properties properties, double x1, double y1, double z1, double x2, double y2, double z2) {
        super(properties, x1, y1, z1, x2, y2, z2);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(COLOR);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            level.setBlockAndUpdate(pos, state.cycle(COLOR));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
