package ua.opu.lab3.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ua.opu.lab3.ui.screens.AddRecipeScreen
import ua.opu.lab3.ui.screens.DetailsRecipeScreen
import ua.opu.lab3.ui.screens.RecipesListScreen
import ua.opu.lab3.viewmodel.RecipeViewModel

@Composable
fun AppNavGraph(navController: NavHostController, viewModel: RecipeViewModel) {
    val recipes by viewModel.recipes.collectAsState()

    NavHost(navController = navController, startDestination = "recipes_list") {

        composable("recipes_list") {
            RecipesListScreen(
                recipes = recipes,
                onRecipeClick = { recipeId ->
                    navController.navigate("details/$recipeId")
                },
                onAddNewRecipe = {
                    navController.navigate("add_recipe")
                }
            )
        }


        composable(
            route = "add_recipe/{recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: -1
            val existingRecipe = if (recipeId > 0) viewModel.getRecipeById(recipeId) else null

            AddRecipeScreen(
                existingRecipe = existingRecipe,
                onSave = { recipe ->
                    if (recipeId > 0) {
                        viewModel.updateRecipe(recipe.copy(id = recipeId))
                    } else {
                        viewModel.addRecipe(recipe)
                    }
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        // 🔍 Экран деталей рецепта
        composable(
            route = "details/{recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: return@composable
            val recipe = viewModel.getRecipeById(recipeId)

            if (recipe != null) {
                DetailsRecipeScreen(
                    recipe = recipe,
                    onEdit = {
                        navController.navigate("add_recipe/$recipeId")
                    },
                    onDelete = {
                        viewModel.deleteRecipe(recipeId)
                        navController.popBackStack()
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}