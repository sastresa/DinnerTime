package org.sastresa.viewmodel

data class HomeViewModel(
    val ingredientsInput: String = "",
    val ingredients: List<String> = emptyList(),
    val recipes: List<RecipeViewModel> = emptyList(),
) {
    val hasIngredients: Boolean = ingredients.isNotEmpty()
    val hasRecipes: Boolean = recipes.isNotEmpty()
    val hasSearched: Boolean = ingredientsInput.isNotBlank()
}
