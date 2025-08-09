package com.example.foodapp.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object FoodList : Screen("food_list")
    object FoodDetail : Screen("detail/{foodJson}")
    object EditProfile : Screen("edit_profile")
}
