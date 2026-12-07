package dev.bsten.farmlnad.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;

public class FarmlnadBlock extends FarmlandBlock {
    public FarmlnadBlock(Properties properties) {
        Block baseBlock = Blocks.DIRT;
        super(baseBlock, properties.randomTicks());
    }
}
