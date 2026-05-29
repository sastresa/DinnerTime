package org.sastresa.usecase

import org.sastresa.data.RecipeEntity
import org.sastresa.data.RecipeRepository
import org.sastresa.viewmodel.HomeViewModel
import org.sastresa.viewmodel.RecipeViewModel
import org.springframework.stereotype.Service

@Service
class SearchRecipesUseCase(
    private val recipeRepository: RecipeRepository,
) {

    fun search(ingredientsInput: String): HomeViewModel {
        val ingredients = parseIngredients(ingredientsInput)
        if (ingredients.isEmpty()) {
            return HomeViewModel(ingredientsInput = ingredientsInput)
        }

        val recipes = recipeRepository.findAll()
            .mapNotNull { recipe -> recipe.toResult(ingredients) }
            .sortedWith(
                compareByDescending<RecipeViewModel> { it.matchedIngredients.size }
                    .thenBy { it.title },
            )
            .take(20)

        return HomeViewModel(
            ingredientsInput = ingredientsInput,
            ingredients = ingredients,
            recipes = recipes,
        )
    }

    private fun parseIngredients(ingredientsInput: String): List<String> =
        ingredientsInput
            .split(",")
            .map { ingredient ->
                ingredient
                    .trim()
                    .lowercase()
                    .replace(Regex("[^a-z0-9\\s-]"), "")
                    .replace(Regex("\\s+"), " ")
            }
            .filter { it.isNotBlank() }
            .distinct()

    private fun RecipeEntity.toResult(availableIngredients: List<String>): RecipeViewModel? {
        val matchedIngredients = availableIngredients.filter { ingredient ->
            normalizedIngredients.contains(ingredient, ignoreCase = true)
        }

        if (matchedIngredients.isEmpty()) {
            return null
        }

        return RecipeViewModel(
            id = id ?: 0,
            title = title,
            matchedIngredients = matchedIngredients,
        )
    }
}
