package ua.opu.lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import ua.opu.lab3.navigation.AppNavGraph
import ua.opu.lab3.ui.theme.Lab3Theme
import ua.opu.lab3.viewmodel.RecipeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3Theme {
                val navController = rememberNavController()
                val viewModel = remember { RecipeViewModel() }

                AppNavGraph(navController = navController, viewModel = viewModel)
            }
        }
    }
}