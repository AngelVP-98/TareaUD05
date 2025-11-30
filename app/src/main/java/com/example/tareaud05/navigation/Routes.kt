package com.example.tareaud05.navigation

sealed class Routes(val route: String) {
    object SplashScreen: Routes("splash_screen")
    object MainMenu: Routes("main_menu")
    object ColorAnimation : Routes("color_animation")
    object AlphaAnimation : Routes("alpha_animation")
    object VisibilityAnimation : Routes("visibility_animation")
    object CounterAnimation : Routes("counter_animation")
    object CrossfadeAnimation : Routes("crossfade_animation")
    object ExpandableAnimation : Routes("expandable_animation")
}