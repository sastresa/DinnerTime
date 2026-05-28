package org.sastresa.view

import kotlin.test.BeforeTest
import kotlin.test.Test
import org.hamcrest.Matchers.containsString
import org.sastresa.data.RecipeEntity
import org.sastresa.data.RecipeRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@SpringBootTest(
    properties = [
        "spring.datasource.url=jdbc:h2:mem:recipe_controller_test",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "app.import-on-startup=false",
    ],
)
@AutoConfigureMockMvc
class DinnerTimeControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var recipeRepository: RecipeRepository

    @BeforeTest
    fun setUp() {
        recipeRepository.deleteAll()
    }

    @Test
    fun `shows home page`() {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk)
            .andExpect(content().string(containsString("Recipe Finder")))
    }

    @Test
    fun `shows parsed ingredients and matching recipes`() {
        recipeRepository.save(
            RecipeEntity(
                title = "Egg Rice",
                ingredients = "egg\nrice\ntomato\nsalt",
                normalizedIngredients = "egg rice tomato salt",
            ),
        )

        mockMvc.perform(get("/search").param("ingredients", "egg, rice"))
            .andExpect(status().isOk)
            .andExpect(content().string(containsString("egg")))
            .andExpect(content().string(containsString("rice")))
            .andExpect(content().string(containsString("Egg Rice")))
    }

    @Test
    fun `shows recipe details`() {
        val recipe = recipeRepository.save(
            RecipeEntity(
                title = "Tomato Rice",
                ingredients = "rice\ntomatoes\nsalt",
                normalizedIngredients = "rice tomatoes salt",
                instructions = "Cook rice\nAdd tomatoes",
                sourceUrl = "https://example.com/tomato-rice",
            ),
        )

        mockMvc.perform(get("/recipes/${recipe.id}"))
            .andExpect(status().isOk)
            .andExpect(content().string(containsString("Tomato Rice")))
            .andExpect(content().string(containsString("Cook rice")))
            .andExpect(content().string(containsString("https://example.com/tomato-rice")))
    }
}