package com.example.foodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.foodapp.data.local.UserDatabase
import com.example.foodapp.data.remote.FoodApi
import com.example.foodapp.repository.Repository
import com.example.foodapp.repository.UserRepository
import com.example.foodapp.ui.theme.FoodAppTheme
import com.example.foodapp.viewmodel.AuthViewModel
import com.example.foodapp.viewmodel.FoodViewModel
import com.example.foodapp.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val userDao = UserDatabase.getDatabase(applicationContext).userDao()
        val userRepository = UserRepository(userDao)
        val authViewModel = AuthViewModel(userRepository)

        val foodRepository = Repository(FoodApi.apiService)
        val foodViewModel = FoodViewModel(foodRepository)

        setContent {
            FoodAppTheme {
                val navController = rememberNavController()
                AppNavGraph(
                    navController = navController,
                    authViewModel = authViewModel,
                    foodViewModel = foodViewModel
                )
            }
        }
    }
}
