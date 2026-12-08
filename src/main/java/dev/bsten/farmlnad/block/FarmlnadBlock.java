package dev.bsten.farmlnad.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.FarmlandWaterManager;
import org.jspecify.annotations.Nullable;

public class FarmlnadBlock extends FarmlandBlock {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");

    public static final int MIN_TICKS_PER_GROW = 100;
    public static final int MAX_TICKS_PER_GROW = 300;

    public FarmlnadBlock(Properties properties) {
        Block baseBlock = Blocks.DIRT;
        super(baseBlock, properties.randomTicks());

        this.registerDefaultState(this.defaultBlockState().setValue(POWERED, false));
    }

    /* OVERRIDES */
    @Override // This one is just for testing, remove with release.
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!player.isCrouching()) return InteractionResult.PASS;

        BlockPos cropPos = pos.above();

        if (level.isClientSide()) {
            return canBoneMeal(level, cropPos) ? InteractionResult.SUCCESS : InteractionResult.PASS;
        }

        boolean appliedBoneMeal = tryBoneMeal(level, cropPos, player);
        return (appliedBoneMeal) ? InteractionResult.SUCCESS_SERVER : InteractionResult.PASS;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // Same logic as FarmlandBlock#randomTick, but doesn't ever revert to base block
        int moisture = (Integer) state.getValue(MOISTURE);
        if (!isNearWater(level, pos) && !level.isRainingAt(pos.above())) {
            if (moisture > 0) {
                level.setBlock(pos, state.setValue(MOISTURE, moisture - 1), Block.UPDATE_CLIENTS);
            }
        } else if (moisture < 7) {
            level.setBlock(pos, state.setValue(MOISTURE, 7), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        tryBoneMeal(level, pos.above(), null);
        level.scheduleTick(pos, this, getNextTickTiming(level));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
        super.createBlockStateDefinition(builder);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!oldState.is(this)) {
            // Update POWERED state if block is powered and should not be, or vice versa
            if (state.getValue(POWERED) != level.hasNeighborSignal(pos)) {
                level.setBlock(pos, state.cycle(POWERED), Block.UPDATE_ALL);
            }
        }
        level.scheduleTick(pos, this, getNextTickTiming(level));
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (!state.hasProperty(POWERED)) return state;
        return state.setValue(POWERED, context.getLevel().hasNeighborSignal(context.getClickedPos()));
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        if (level.isClientSide()) return;

        boolean hasNeighborSignal = level.hasNeighborSignal(pos);
        boolean wasPowered = state.getValue(POWERED);

        if (wasPowered == hasNeighborSignal) return; // No need to update POWERED

        level.setBlock(pos, state.cycle(POWERED), Block.UPDATE_CLIENTS);

        if (!wasPowered) {
            tryBoneMeal(level, pos.above(), null);
        }
    }

    /* END OVERRIDES */

    /* HELPERS */
    // Copied from FarmlandBlock#isNearWater
    private static boolean isNearWater(LevelReader level, BlockPos pos) {
        BlockState farmlnad = level.getBlockState(pos);
        return level.findBlocksIn(pos.offset(-4, 0, -4), pos.offset(4, 1, 4))
                .filterState((state) -> farmlnad.canBeHydrated(level, pos, state.getFluidState())).anyMatched() || FarmlandWaterManager.hasBlockWaterTicket(level, pos);
    }

    private static boolean tryBoneMeal(Level level, BlockPos cropPos, @Nullable Player player) {
        return BoneMealItem.applyBonemeal(new ItemStack(Items.BONE_MEAL), level, cropPos, player);
    }

    private static boolean canBoneMeal(Level level, BlockPos cropPos) {
        BlockState cropState = level.getBlockState(cropPos);

        if (cropState.getBlock() instanceof BonemealableBlock bonemealableBlock) {
            return bonemealableBlock.isValidBonemealTarget(level, cropPos, cropState, BonemealSource.INTERACTION);
        }

        return false;
    }

    private static int getNextTickTiming(Level level) {
        return level.getRandom().nextIntBetweenInclusive(MIN_TICKS_PER_GROW, MAX_TICKS_PER_GROW);
    }

    /* END HELPERS */
}
