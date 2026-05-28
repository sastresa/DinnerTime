package org.sastresa.usecase

import org.sastresa.data.RecipeEntity
import org.sastresa.data.RecipeRepository
import org.sastresa.viewmodel.RecipeViewModel
import org.springframework.stereotype.Service

@Service
class GetRecipeUseCase(
    private val recipeRepository: RecipeRepository
){
    fun getRecipe(id: Long): RecipeViewModel? =
        recipeRepository.findById(id)
            .map { it.toViewModel() }
            .orElse(null)

    private fun RecipeEntity.toViewModel(): RecipeViewModel =
        RecipeViewModel(
            id = id ?: 0,
            title = title,
            ingredients = ingredients.lines().map { it.trim() }.filter { it.isNotBlank() },
            instructions = instructions.orEmpty().lines().map { it.trim() }.filter { it.isNotBlank() },
            sourceUrl = sourceUrl,
        )
}