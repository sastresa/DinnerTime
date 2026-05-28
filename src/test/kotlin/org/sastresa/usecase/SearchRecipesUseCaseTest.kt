package org.sastresa.usecase

import org.sastresa.data.RecipeRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.mockito.Mockito.`when`
import org.mockito.Mockito.mock
import org.sastresa.data.RecipeEntity

class SearchRecipesUseCaseTest {
    private val recipeRepository = mock(RecipeRepository::class.java)
    private val searchRecipesUseCase = SearchRecipesUseCase(recipeRepository)

    @Test
    fun `parses comma separated ingredients and ranks recipes by matched ingredients`() {
        `when`(recipeRepository.findAll()).thenReturn(
            listOf(
                recipe(id = 1, title = "Plain Rice", normalizedIngredients = "rice water salt"),
                recipe(id = 2, title = "Egg with fries", normalizedIngredients = "egg potato"),
                recipe(id = 3, title = "Tomato Soup", normalizedIngredients = "tomato onion stock"),
            ),
        )

        val results = searchRecipesUseCase.search(" egg, rice , potato ")

        assertEquals(listOf("egg", "rice", "potato"), results.ingredients)
        assertEquals("Egg with fries", results.recipes.first().title)
        assertEquals(listOf("egg", "potato"), results.recipes.first().matchedIngredients)
    }

    @Test
    fun `returns no recipes for blank input`() {
        val result = searchRecipesUseCase.search("   ")

        assertTrue(result.ingredients.isEmpty())
        assertTrue(result.recipes.isEmpty())
    }

    private fun recipe(
        id: Long,
        title: String,
        normalizedIngredients: String,
    ) = RecipeEntity(
        id = id,
        title = title,
        ingredients = normalizedIngredients,
        normalizedIngredients = normalizedIngredients,
    )
}