package dev.bsten.farmlnad.datagen;

import dev.bsten.farmlnad.setup.BlockRegistry;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected void generate() {
        dropSelf(BlockRegistry.FARMLNAD.get());
        dropSelf(BlockRegistry.RICH_FARMLNAD.get());
        dropSelf(BlockRegistry.RICHER_FARMLNAD.get());
        dropSelf(BlockRegistry.RICHEST_FARMLNAD.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BlockRegistry.BLOCKS.getEntries().stream().map(Holder::value).toList();
    }
}
