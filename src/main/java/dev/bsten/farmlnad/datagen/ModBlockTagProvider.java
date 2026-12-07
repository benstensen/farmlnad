package dev.bsten.farmlnad.datagen;

import dev.bsten.farmlnad.Farmlnad;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Farmlnad.MOD_ID);
    }
    @Override
    protected void addTags(HolderLookup.Provider provider) {

    }
}
