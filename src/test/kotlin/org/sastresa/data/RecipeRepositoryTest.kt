package org.sastresa.data

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@DataJpaTest
class RecipeRepositoryTest {
    @Autowired
    private lateinit var recipeRepository: RecipeRepository

    @Test
    fun `saves and reads a recipe`() {
        val savedRecipe = recipeRepository.save(
            RecipeEntity(
                title = "Tomato Rice",
                ingredients = "1 cup rice\n2 tomatoes",
                normalizedIngredients = "rice tomatoes",
                instructions = "Cook the rice with tomatoes.",
                sourceUrl = "https://example.com/tomato-rice",
            ),
        )

        val recipe = recipeRepository.findById(savedRecipe.id!!).orElse(null)

        assertNotNull(recipe)
        assertEquals("Tomato Rice", recipe.title)
        assertEquals("rice tomatoes", recipe.normalizedIngredients)
        assertEquals("Cook the rice with tomatoes.", recipe.instructions)
        assertEquals("https://example.com/tomato-rice", recipe.sourceUrl)
    }
}