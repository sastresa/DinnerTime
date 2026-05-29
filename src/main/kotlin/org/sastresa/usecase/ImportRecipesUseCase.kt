package org.sastresa.usecase

import org.sastresa.data.RecipeEntity
import org.sastresa.data.RecipeRepository
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import java.io.InputStream
import org.springframework.stereotype.Service

@Service
class ImportRecipesUseCase(
    private val recipeRepository: RecipeRepository,
) {
    private val objectMapper = ObjectMapper().registerKotlinModule()

    fun importRecipes(): Int {
        if (recipeRepository.count() > 0) {
            return 0
        }

        val recipes = openRecipesJson().use { inputStream ->
            objectMapper.readValue(inputStream, object : TypeReference<List<Map<String, Any?>>>() {})
        }
            .mapNotNull { it.toRecipeEntity() }

        recipeRepository.saveAll(recipes)
        return recipes.size
    }

    private fun openRecipesJson(): InputStream =
        Thread.currentThread().contextClassLoader.getResourceAsStream("recipes-en.json")
            ?: error("Could not find recipes-en.json in resources")

    private fun Map<String, Any?>.toRecipeEntity(): RecipeEntity? {
        val title = stringValue("title", "name") ?: return null
        val ingredients = listValue("ingredients")
        if (ingredients.isEmpty()) {
            return null
        }

        return RecipeEntity(
            title = title,
            ingredients = ingredients.joinToString("\n"),
            normalizedIngredients = ingredients.joinToString(" ") { it.lowercase() },
            instructions = listValue("instructions", "directions").joinToString("\n").ifBlank { null },
            sourceUrl = stringValue("url", "source", "sourceUrl"),
        )
    }

    private fun Map<String, Any?>.stringValue(vararg keys: String): String? =
        keys.firstNotNullOfOrNull { key ->
            when (val value = this[key]) {
                is String -> value.trim().ifBlank { null }
                else -> null
            }
        }

    private fun Map<String, Any?>.listValue(vararg keys: String): List<String> =
        keys.firstNotNullOfOrNull { key ->
            when (val value = this[key]) {
                is List<*> -> value.mapNotNull { it?.toString()?.trim() }.filter { it.isNotBlank() }
                is String -> value.lines().map { it.trim() }.filter { it.isNotBlank() }
                else -> null
            }
        } ?: emptyList()
}
