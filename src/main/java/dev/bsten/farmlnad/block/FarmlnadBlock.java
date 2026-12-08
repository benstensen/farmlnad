package dev.bsten.farmlnad.block;

import dev.bsten.farmlnad.setup.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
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
import net.neoforged.neoforge.common.FarmlandWaterManager;
import org.jspecify.annotations.Nullable;

public class FarmlnadBlock extends FarmlandBlock {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");

    private final int minTicksPerGrow;
    private final int maxTicksPerGrow;

    public FarmlnadBlock(Properties properties, GrowthSpeed growthSpeed) {
        Block baseBlock = Blocks.DIRT;
        super(baseBlock, properties.randomTicks());

        this.registerDefaultState(this.defaultBlockState().setValue(POWERED, false));

        minTicksPerGrow = growthSpeed.minTicksPerGrow();
        maxTicksPerGrow = growthSpeed.maxTicksPerGrow();
    }

    /* OVERRIDES */
    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // Same logic as FarmlandBlock#randomTick, but doesn't ever revert to base block
        int moisture = state.getValue(MOISTURE);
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
        tryBoneMeal(level, pos.above(), false);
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

        if (!wasPowered && Config.GROW_ON_REDSTONE_PULSE.getAsBoolean()) { // Unpowered -> Powered
            BlockPos cropPos = pos.above();
            tryBoneMeal(level, cropPos, true);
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

    private static boolean tryBoneMeal(Level level, BlockPos cropPos, boolean showParticlesOnSuccess) {
        if (!level.getBlockState(cropPos).is(BlockTags.CROPS)) return false;

        boolean success = BoneMealItem.applyBonemeal(new ItemStack(Items.BONE_MEAL), level, cropPos, null);
        if (success && showParticlesOnSuccess) {
            level.levelEvent(LevelEvent.PARTICLES_BEE_GROWTH, cropPos, 10);
        }

        return success;
    }

    private int getNextTickTiming(Level level) {
        return level.getRandom().nextIntBetweenInclusive(minTicksPerGrow, maxTicksPerGrow);
    }

    /* END HELPERS */
}
