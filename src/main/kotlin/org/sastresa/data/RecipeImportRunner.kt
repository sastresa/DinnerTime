package org.sastresa.data

import org.sastresa.usecase.ImportRecipesUseCase
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component

@Component
class RecipeImportRunner(
    private val importRecipesUseCase: ImportRecipesUseCase,
    @Value("\${app.import-on-startup:true}")
    private val importOnStartup: Boolean,
) : ApplicationRunner {

    override fun run(args: ApplicationArguments) {
        if (importOnStartup) {
            importRecipesUseCase.importRecipes()
        }
    }
}