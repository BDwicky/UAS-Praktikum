package com.example.foodapp.ui.screen.food

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.foodapp.model.Food
import com.example.foodapp.navigation.Screen
import com.example.foodapp.ui.screen.profile.EditProfileScreen
import com.example.foodapp.viewmodel.FoodViewModel
import com.example.foodapp.viewmodel.AuthViewModel
import com.google.gson.Gson
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun FoodNavGraph(
    navController: NavHostController,
    foodViewModel: FoodViewModel,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(navController = navController, startDestination = "list", modifier = modifier) {
        composable("list") {
            FoodListScreen(navController, foodViewModel)
        }
        composable(
            "detail/{foodJson}",
            arguments = listOf(navArgument("foodJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val foodJson = backStackEntry.arguments?.getString("foodJson")?.let {
                URLDecoder.decode(it, StandardCharsets.UTF_8.toString())
            }
            val food = Gson().fromJson(foodJson, Food::class.java)
            FoodDetailScreen(food = food)
        }
        composable(Screen.EditProfile.route) {
            EditProfileScreen(authViewModel = authViewModel)
        }
    }
}
