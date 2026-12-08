package dev.bsten.farmlnad.datagen;

import dev.bsten.farmlnad.Farmlnad;
import dev.bsten.farmlnad.setup.BlockRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Farmlnad.MOD_ID);
    }
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.SUPPORTS_CROPS)
                .add(BlockRegistry.FARMLNAD.key())
                .add(BlockRegistry.RICH_FARMLNAD.key())
                .add(BlockRegistry.RICHER_FARMLNAD.key())
                .add(BlockRegistry.RICHEST_FARMLNAD.key());
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(BlockRegistry.FARMLNAD.key())
                .add(BlockRegistry.RICH_FARMLNAD.key())
                .add(BlockRegistry.RICHER_FARMLNAD.key())
                .add(BlockRegistry.RICHEST_FARMLNAD.key());
        tag(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                .add(BlockRegistry.FARMLNAD.key())
                .add(BlockRegistry.RICH_FARMLNAD.key())
                .add(BlockRegistry.RICHER_FARMLNAD.key())
                .add(BlockRegistry.RICHEST_FARMLNAD.key());
    }
}
