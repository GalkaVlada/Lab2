package ua.opu.lab3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ua.opu.lab3.data.Difficulty
import ua.opu.lab3.data.Recipe

@Composable
fun AddRecipeScreen(
    existingRecipe: Recipe?,
    onSave: (Recipe) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(existingRecipe?.name ?: "") }
    var ingredients by remember { mutableStateOf(existingRecipe?.ingredients ?: "") }
    var instructions by remember { mutableStateOf(existingRecipe?.instructions ?: "") }
    var time by remember { mutableStateOf(existingRecipe?.cookingTimeMinutes?.toString() ?: "") }
    var difficulty by remember { mutableStateOf(existingRecipe?.difficulty ?: Difficulty.EASY) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Назва рецепту") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ingredients,
            onValueChange = { ingredients = it },
            label = { Text("Інгредієнти") },
            minLines = 2,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = instructions,
            onValueChange = { instructions = it },
            label = { Text("Інструкції") },
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Час приготування (хв)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = onCancel) {
                Text("Скасувати")
            }
            Button(onClick = {
                val timeInt = time.toIntOrNull() ?: 0
                val recipe = Recipe(
                    name = name,
                    ingredients = ingredients,
                    instructions = instructions,
                    cookingTimeMinutes = timeInt,
                    difficulty = difficulty
                )
                onSave(recipe)
            }) {
                Text("Зберегти")
            }
        }
    }
}