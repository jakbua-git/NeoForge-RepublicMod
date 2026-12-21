package net.acaer.RepublicMod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CopperWireBlock extends Block {

    public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
    public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
    public static final BooleanProperty EAST = BlockStateProperties.EAST;
    public static final BooleanProperty WEST = BlockStateProperties.WEST;
    public static final BooleanProperty UP = BlockStateProperties.UP;
    public static final BooleanProperty DOWN = BlockStateProperties.DOWN;

    private final VoxelShape[] shapes = new VoxelShape[64];

    public CopperWireBlock(Properties properties, double thickness) {
        super(properties);

        registerDefaultState(stateDefinition.any()
                .setValue(NORTH, false)
                .setValue(SOUTH, false)
                .setValue(EAST, false)
                .setValue(WEST, false)
                .setValue(UP, false)
                .setValue(DOWN, false));

        createShapes(thickness);
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NORTH, SOUTH, EAST, WEST, UP, DOWN);
    }

    private static BooleanProperty getProperty(Direction direction) {
        return switch (direction) {
            case NORTH -> NORTH;
            case SOUTH -> SOUTH;
            case EAST -> EAST;
            case WEST -> WEST;
            case UP -> UP;
            case DOWN -> DOWN;
        };
    }

    private boolean canConnect(BlockState state) {
        return state.getBlock() instanceof CopperWireBlock;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = defaultBlockState();

        for (Direction direction : Direction.values()) {
            BlockState neighbour = context.getLevel().getBlockState(
                    context.getClickedPos().relative(direction));

            state = state.setValue(
                    getProperty(direction), canConnect(neighbour));
        }

        return state;
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction direction,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random) {

        return state.setValue(
                getProperty(direction), canConnect(neighbourState));
    }

    private void createShapes(double thickness) {
        double min = (8.0 - thickness / 2.0) / 16.0;
        double max = (8.0 + thickness / 2.0) / 16.0;

        VoxelShape core = Shapes.box(min, min, min, max, max, max);

        for (int i = 0; i < 64; i++) {
            VoxelShape shape = core;

            for (Direction direction : Direction.values()) {
                if ((i & (1 << direction.ordinal())) == 0) {
                    continue;
                }

                VoxelShape arm = switch (direction) {
                    case NORTH -> Shapes.box(min, min, 0, max, max, min);
                    case SOUTH -> Shapes.box(min, min, max, max, max, 1);
                    case WEST -> Shapes.box(0, min, min, min, max, max);
                    case EAST -> Shapes.box(max, min, min, 1, max, max);
                    case DOWN -> Shapes.box(min, 0, min, max, min, max);
                    case UP -> Shapes.box(min, max, min, max, 1, max);
                };

                shape = Shapes.or(shape, arm);
            }

            shapes[i] = shape;
        }
    }

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context) {

        int index = 0;

        for (Direction direction : Direction.values()) {
            if (state.getValue(getProperty(direction))) {
                index |= 1 << direction.ordinal();
            }
        }

        return shapes[index];
    }
}