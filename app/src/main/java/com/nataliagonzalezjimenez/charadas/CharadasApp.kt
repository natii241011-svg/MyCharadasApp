package com.nataliagonzalezjimenez.charadas
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
@Composable
fun CharadasApp() {
    val navController = rememberNavController()
    Surface(color = Color.White) {
        NavHost(navController = navController, startDestination = "start") {

            composable("start") {
                StartScreen(onCategorySelected = { categoria ->
                    navController.navigate("game/$categoria")
                })
            }

            composable(
                route = "game/{categoria}",
                arguments = listOf(navArgument("categoria") { type = NavType.StringType })
            ) { backStackEntry ->
                val categoria = backStackEntry.arguments?.getString("categoria") ?: ""
                GameScreen(
                    categoria = categoria,
                    onGameEnd = { puntaje ->
                        navController.navigate("end/$puntaje")
                    }
                )
            }

            composable(
                route = "end/{puntaje}",
                arguments = listOf(navArgument("puntaje") { type = NavType.IntType })
            ) { backStackEntry ->
                val puntaje = backStackEntry.arguments?.getInt("puntaje") ?: 0
                EndScreen(
                    puntaje = puntaje,
                    onRestart = {
                        navController.navigate("start") {
                            popUpTo("start") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
