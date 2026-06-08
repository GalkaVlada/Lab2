package ua.opu.lab3.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ua.opu.lab3.data.Difficulty
import ua.opu.lab3.data.Recipe

class RecipeViewModel : ViewModel() {

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private var nextId = 1

    init {
        addRecipe(
            Recipe(
                id = nextId++,
                name = "Борщ",
                ingredients = "Буряк, картопля, капуста, морква, м'ясо",
                instructions = "Зварити бульйон, додати овочі та варити до готовності",
                cookingTimeMinutes = 90,
                difficulty = Difficulty.MEDIUM
            )
        )
        addRecipe(
            Recipe(
                id = nextId++,
                name = "Деруни",
                ingredients = "Картопля, цибуля, яйце, борошно",
                instructions = "Натерти картоплю, змішати інгредієнти та обсмажити на сковороді",
                cookingTimeMinutes = 30,
                difficulty = Difficulty.EASY
            )
        )
        addRecipe(
            Recipe(
                id = nextId++,
                name = "Чізкейк",
                ingredients = "Сир кремовий, печиво, масло, цукор, яйця",
                instructions = "Підготувати основу з печива, додати начинку та випікати",
                cookingTimeMinutes = 70,
                difficulty = Difficulty.HARD
            )
        )
    }

    fun addRecipe(recipe: Recipe) {
        val newRecipe = if (recipe.id == 0) recipe.copy(id = nextId++) else recipe
        _recipes.value = _recipes.value + newRecipe
    }

    fun updateRecipe(updatedRecipe: Recipe) {
        _recipes.value = _recipes.value.map {
            if (it.id == updatedRecipe.id) updatedRecipe else it
        }
    }

    fun deleteRecipe(id: Int) {
        _recipes.value = _recipes.value.filter { it.id != id }
    }

    fun getRecipeById(id: Int): Recipe? {
        return _recipes.value.find { it.id == id }
    }
}