package com.example.foodapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.foodapp.model.Food
import com.example.foodapp.ui.screen.auth.LoginScreen
import com.example.foodapp.ui.screen.auth.RegisterScreen
import com.example.foodapp.ui.screen.food.FoodDetailScreen
import com.example.foodapp.ui.screen.food.FoodListScreen
import com.example.foodapp.viewmodel.AuthViewModel
import com.example.foodapp.viewmodel.FoodViewModel
import com.google.gson.Gson
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun AppNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    foodViewModel: FoodViewModel
) {
    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.FoodList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                authViewModel = authViewModel,
                onRegisterSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.FoodList.route) {
            FoodListScreen(navController = navController, foodViewModel = foodViewModel)
        }

        composable(
            route = "detail/{foodJson}",
            arguments = listOf(navArgument("foodJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val json = backStackEntry.arguments?.getString("foodJson")?.let {
                URLDecoder.decode(it, StandardCharsets.UTF_8.toString())
            }
            val food = Gson().fromJson(json, Food::class.java)
            FoodDetailScreen(food = food)
        }
    }
}
