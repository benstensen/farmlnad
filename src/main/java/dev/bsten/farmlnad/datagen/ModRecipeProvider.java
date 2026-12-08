package dev.bsten.farmlnad.datagen;

import dev.bsten.farmlnad.setup.BlockRegistry;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.MISC, BlockRegistry.FARMLNAD.get())
                .pattern(" N ")
                .pattern("GDM")
                .pattern("RRR")
                .define('D', Items.DIRT)
                .define('G', Items.GRASS_BLOCK).define('N', Items.NETHERITE_HOE).define('M', Items.MYCELIUM)
                .define('R', Items.ROOTED_DIRT)
                .unlockedBy(getHasName(Items.DIAMOND_HOE), has(Items.DIAMOND_HOE))
                .save(output);

        shaped(RecipeCategory.MISC, BlockRegistry.RICH_FARMLNAD.get())
                .pattern(" B ")
                .pattern("BFB")
                .pattern(" B ")
                .define('B', Items.EMERALD_BLOCK)
                .define('F', BlockRegistry.FARMLNAD)
                .unlockedBy(getHasName(BlockRegistry.FARMLNAD), has(BlockRegistry.FARMLNAD))
                .save(output);

        shaped(RecipeCategory.MISC, BlockRegistry.RICHER_FARMLNAD.get())
                .pattern(" B ")
                .pattern("BFB")
                .pattern(" B ")
                .define('B', Items.DIAMOND_BLOCK)
                .define('F', BlockRegistry.RICH_FARMLNAD)
                .unlockedBy(getHasName(BlockRegistry.RICH_FARMLNAD), has(BlockRegistry.RICH_FARMLNAD))
                .save(output);

        shaped(RecipeCategory.MISC, BlockRegistry.RICHEST_FARMLNAD.get())
                .pattern(" N ")
                .pattern("NFN")
                .pattern(" N ")
                .define('N', Items.NETHERITE_INGOT)
                .define('F', BlockRegistry.RICHER_FARMLNAD)
                .unlockedBy(getHasName(BlockRegistry.RICHER_FARMLNAD), has(BlockRegistry.RICHER_FARMLNAD))
                .save(output);
    }
}
