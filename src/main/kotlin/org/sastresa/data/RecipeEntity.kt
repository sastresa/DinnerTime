package org.sastresa.data

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "recipes")
class RecipeEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val title: String,

    @Column(nullable = false, columnDefinition = "text")
    val ingredients: String,

    @Column(nullable = false, columnDefinition = "text")
    val normalizedIngredients: String,

    @Column(columnDefinition = "text")
    val instructions: String? = null,

    val sourceUrl: String? = null,
)
