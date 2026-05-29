package org.sastresa.viewmodel

data class RecipeViewModel(
    val id: Long,
    val title: String,
    val ingredients: List<String> = emptyList(),
    val matchedIngredients: List<String> = emptyList(),
    val instructions: List<String> = emptyList(),
    val sourceUrl: String? = null,
) {
    @Suppress("unused") //Used in mustache files
    val hasInstructions: Boolean = instructions.isNotEmpty()
    @Suppress("unused") //Used in mustache files
    val hasSourceUrl: Boolean = !sourceUrl.isNullOrBlank()
}