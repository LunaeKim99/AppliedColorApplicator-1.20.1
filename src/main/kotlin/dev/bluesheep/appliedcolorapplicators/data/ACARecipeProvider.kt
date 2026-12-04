package dev.bluesheep.appliedcolorapplicators.data

import appeng.core.definitions.AEBlocks
import appeng.core.definitions.AEItems
import dev.bluesheep.appliedcolorapplicators.AppliedColorApplicators.rl
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems
import net.minecraft.data.PackOutput
import net.minecraft.data.recipes.FinishedRecipe
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.data.recipes.ShapedRecipeBuilder
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder
import net.minecraft.world.item.crafting.Ingredient
import net.minecraftforge.common.Tags
import java.util.function.Consumer

class ACARecipeProvider(output: PackOutput) : RecipeProvider(output) {
    override fun buildRecipes(recipeOutput: Consumer<FinishedRecipe>) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ACAItems.INFINITY_DYES_CELL)
            .pattern("QGQ")
            .pattern("RSB")
            .pattern("NNN")
            .define('R', Tags.Items.DYES_RED)
            .define('G', Tags.Items.DYES_GREEN)
            .define('B', Tags.Items.DYES_BLUE)
            .define('Q', AEBlocks.QUARTZ_VIBRANT_GLASS)
            .define('S', AEBlocks.MYSTERIOUS_CUBE)
            .define('N', Tags.Items.INGOTS_NETHERITE)
            .unlockedBy("has_mysterious_cube", RecipeProvider.has(AEBlocks.MYSTERIOUS_CUBE))
            .save(recipeOutput)

        SmithingTransformRecipeBuilder.smithing(
            Ingredient.of(AEItems.SINGULARITY),
            Ingredient.of(AEItems.COLOR_APPLICATOR),
            Ingredient.of(ACAItems.INFINITY_DYES_CELL),
            RecipeCategory.MISC,
            ACAItems.INFINITY_COLOR_APPLICATOR
        )
            .unlocks("has_infinity_dyes_cell", RecipeProvider.has(ACAItems.INFINITY_DYES_CELL))
            .save(recipeOutput, rl("infinity_color_applicator"))
    }
}
