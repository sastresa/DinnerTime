package org.sastresa.data

import org.springframework.data.jpa.repository.JpaRepository

interface RecipeRepository: JpaRepository<RecipeEntity, Long> {
}