package org.sastresa.viewmodel

data class HomeViewModel(
    val ingredientsInput: String = "",
    val ingredients: List<String> = emptyList(),
    val recipes: List<RecipeViewModel> = emptyList(),
)
