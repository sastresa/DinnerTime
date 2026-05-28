package org.sastresa.view

import org.sastresa.usecase.GetRecipeUseCase
import org.sastresa.usecase.SearchRecipesUseCase
import org.sastresa.viewmodel.HomeViewModel
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.server.ResponseStatusException

@Controller
class DinnerTimeController(
    private val searchRecipesUseCase: SearchRecipesUseCase,
    private val getRecipeUseCase: GetRecipeUseCase
) {
    @GetMapping("/")
    fun home(model: Model): String {
        model.addAttribute("viewModel", HomeViewModel())
        return "home"
    }

    @GetMapping("/search")
    fun search(
        @RequestParam ingredients: String,
        model: Model,
    ): String {
        model.addAttribute("viewModel", searchRecipesUseCase.search(ingredients))
        return "home"
    }

    @GetMapping("/recipes/{id}")
    fun recipe(
        @PathVariable id: Long,
        model: Model,
    ): String {
        val recipe = getRecipeUseCase.getRecipe(id)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

        model.addAttribute("recipe", recipe)
        return "recipe"
    }
}