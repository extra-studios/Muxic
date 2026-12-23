package com.musicstudio;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

/** A decoration block that faces the player, has its own hitbox and drops itself. */
public class StudioBlock extends HorizontalDirectionalBlock {
    private final VoxelShape north, east, south, west;

    /** The box is given for a north-facing block, in pixels (0-16). */
    public StudioBlock(Properties properties, double x1, double y1, double z1, double x2, double y2, double z2) {
        super(properties);
        north = Block.box(x1, y1, z1, x2, y2, z2);
        east = Block.box(16 - z2, y1, x1, 16 - z1, y2, x2);
        south = Block.box(16 - x2, y1, 16 - z2, 16 - x1, y2, 16 - z1);
        west = Block.box(z1, y1, 16 - x2, z2, y2, 16 - x1);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        // Only used by data-driven block definitions, which these blocks don't use.
        return simpleCodec(p -> new StudioBlock(p, 0, 0, 0, 16, 16, 16));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case EAST -> east;
            case SOUTH -> south;
            case WEST -> west;
            default -> north;
        };
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(new ItemStack(this));
    }
}
