package dev.bsten.farmlnad.datagen;

import dev.bsten.farmlnad.Farmlnad;
import dev.bsten.farmlnad.setup.BlockRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class ModBlockModelProvider extends ModelProvider {
    public ModBlockModelProvider(PackOutput output) {
        super(output, Farmlnad.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        createFarmlandHelper(blockModels, BlockRegistry.FARMLNAD.get());
        createFarmlandHelper(blockModels, BlockRegistry.RICH_FARMLNAD.get());
        createFarmlandHelper(blockModels, BlockRegistry.RICHER_FARMLNAD.get());
        createFarmlandHelper(blockModels, BlockRegistry.RICHEST_FARMLNAD.get());
    }

    private void createFarmlandHelper(BlockModelGenerators blockModels, Block block) {
        Material sideMaterial = TextureMapping.getBlockTexture(Blocks.DIRT);
        blockModels.createFarmland(block, sideMaterial, sideMaterial, ModelTemplates.CUBE_BOTTOM_TOP_INDENTED);
    }
}
