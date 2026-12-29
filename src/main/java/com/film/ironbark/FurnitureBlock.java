package com.film.ironbark;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class FurnitureBlock extends HorizontalFacingBlock {
    private final VoxelShape[] shapes = new VoxelShape[4];

    public FurnitureBlock(Settings settings, double[][] boxes) {
        super(settings);
        for (int turn = 0; turn < 4; turn++) {
            VoxelShape shape = VoxelShapes.empty();
            for (double[] b : boxes) {
                double x1 = b[0], z1 = b[2], x2 = b[3], z2 = b[5];
                for (int i = 0; i < turn; i++) {
                    double nx1 = 16 - z2, nx2 = 16 - z1, nz1 = x1, nz2 = x2;
                    x1 = nx1; x2 = nx2; z1 = nz1; z2 = nz2;
                }
                shape = VoxelShapes.union(shape, Block.createCuboidShape(x1, b[1], z1, x2, b[4], z2));
            }
            shapes[turn] = shape;
        }
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        Direction facing = state.get(FACING);
        int turn = facing == Direction.EAST ? 1 : facing == Direction.SOUTH ? 2 : facing == Direction.WEST ? 3 : 0;
        return shapes[turn];
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        return getDefaultState().with(FACING, context.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}
