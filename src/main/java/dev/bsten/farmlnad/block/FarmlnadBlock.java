package dev.bsten.farmlnad.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.FarmlandWaterManager;

public class FarmlnadBlock extends FarmlandBlock {
    public FarmlnadBlock(Properties properties) {
        Block baseBlock = Blocks.DIRT;
        super(baseBlock, properties.randomTicks());
    }

    /* Overrides */

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int moisture = (Integer) state.getValue(MOISTURE);
        if (!isNearWater(level, pos) && !level.isRainingAt(pos.above())) {
            if (moisture > 0) {
                level.setBlock(pos, state.setValue(MOISTURE, moisture - 1), Block.UPDATE_CLIENTS);
            }
        } else if (moisture < 7) {
            level.setBlock(pos, state.setValue(MOISTURE, 7), Block.UPDATE_CLIENTS);
        }
    }

    /* End Overrides */

    // Copied from FarmlandBlock#isNearWater
    private static boolean isNearWater(LevelReader level, BlockPos pos) {
        BlockState farmlnad = level.getBlockState(pos);
        return level.findBlocksIn(pos.offset(-4, 0, -4), pos.offset(4, 1, 4))
                .filterState((state) -> farmlnad.canBeHydrated(level, pos, state.getFluidState())).anyMatched() || FarmlandWaterManager.hasBlockWaterTicket(level, pos);
    }
}
