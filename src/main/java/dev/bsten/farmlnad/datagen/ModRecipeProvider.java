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
    }
}
