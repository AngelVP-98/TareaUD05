package com.example.tareaud05.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.tareaud05.*

@Composable
fun Navigation() {
    //Constante para gestionar el estado y se debe propagar entre todas las pantallas
    val navController = rememberNavController()

    //Elemento que conoce las diferentes pantallas y cual es la primera en lanzarse
    NavHost(
        navController = navController,
        startDestination = Routes.SplashScreen.route
    ){
        composable(route = Routes.SplashScreen.route) {
            SplashScreen(navController)
        }

        composable(route = Routes.MainMenu.route) {
            MenuPrincipal(navController)
        }

        composable(route = Routes.ColorAnimation.route) {
            ColorAnimation(navController)
        }

        composable(route = Routes.AlphaAnimation.route) {
            AlphaAnimation(navController)
        }

        composable(route = Routes.VisibilityAnimation.route) {
            VisibilityAnimation(navController)
        }

        composable(route = Routes.CounterAnimation.route) {
            CounterAnimation(navController)
        }

        composable(route = Routes.CrossfadeAnimation.route) {
            CrossfadeAnimation(navController)
        }

        composable(route = Routes.ExpandableAnimation.route) {
            ExpandableAnimation(navController)
        }
    }
}