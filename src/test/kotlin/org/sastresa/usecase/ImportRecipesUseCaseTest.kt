package org.sastresa.usecase

import org.sastresa.data.RecipeRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.mockito.ArgumentCaptor
import org.mockito.Mockito.`when`
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.sastresa.data.RecipeEntity

class ImportRecipesUseCaseTest {

    private val recipeRepository = mock(RecipeRepository::class.java)
    private val importRecipesUseCase = ImportRecipesUseCase(recipeRepository)

    @Test
    fun `imports recipes from bundled json file`() {
        `when`(recipeRepository.count()).thenReturn(0)

        val importedCount = importRecipesUseCase.importRecipes()

        val recipes = capturedRecipes()
        assertTrue(importedCount > 0)
        assertTrue(recipes.isNotEmpty())
        assertEquals("Golden Sweet Cornbread", recipes.first().title)
        assertTrue(recipes.first().ingredients.contains("all-purpose flour"))
        assertTrue(recipes.first().normalizedIngredients.contains("all-purpose flour"))
    }

    @Test
    fun `does not import when recipes already exist`() {
        `when`(recipeRepository.count()).thenReturn(3)

        val importedCount = importRecipesUseCase.importRecipes()

        assertEquals(0, importedCount)
        verify(recipeRepository, never()).saveAll(emptyList<RecipeEntity>())
    }

    @Suppress("UNCHECKED_CAST")
    private fun capturedRecipes(): List<RecipeEntity> {
        val captor = ArgumentCaptor.forClass(List::class.java) as ArgumentCaptor<List<RecipeEntity>>
        verify(recipeRepository).saveAll(captor.capture())
        return captor.value
    }
}