package com.example.recipebookapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipebookapp.ui.DetailScreen
import com.example.recipebookapp.ui.HomeScreen
import com.example.recipebookapp.ui.RecipeViewModel
import com.example.recipebookapp.ui.theme.RecipeBookAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipeBookAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Inisialisasi NavController dan ViewModel yang sama untuk semua layar
                    val navController = rememberNavController()
                    val sharedViewModel: RecipeViewModel = viewModel()

                    // Mengatur Rute Navigasi
                    NavHost(navController = navController, startDestination = "home") {

                        // Rute Halaman Utama
                        composable("home") {
                            HomeScreen(
                                viewModel = sharedViewModel,
                                onMealClick = { mealId ->
                                    navController.navigate("detail/$mealId")
                                }
                            )
                        }

                        // Rute Halaman Detail (Menerima parameter mealId)
                        composable(
                            route = "detail/{mealId}",
                            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val mealId = backStackEntry.arguments?.getString("mealId") ?: ""
                            DetailScreen(
                                mealId = mealId,
                                viewModel = sharedViewModel,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}