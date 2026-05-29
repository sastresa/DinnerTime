package org.sastresa.viewmodel

data class HomeViewModel(
    val ingredientsInput: String = "",
    val ingredients: List<String> = emptyList(),
    val recipes: List<RecipeViewModel> = emptyList(),
) {
    @Suppress("unused") //Used in mustache files
    val hasIngredients: Boolean = ingredients.isNotEmpty()
    @Suppress("unused") //Used in mustache files
    val hasRecipes: Boolean = recipes.isNotEmpty()
    @Suppress("unused") //Used in mustache files
    val hasSearched: Boolean = ingredientsInput.isNotBlank()
}

