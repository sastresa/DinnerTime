package org.sastresa.data

import org.sastresa.usecase.ImportRecipesUseCase
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component

@Component
class RecipeImportRunner(
    private val importRecipesUseCase: ImportRecipesUseCase,
) : ApplicationRunner {

    override fun run(args: ApplicationArguments) {
        importRecipesUseCase.importRecipes()
    }
}