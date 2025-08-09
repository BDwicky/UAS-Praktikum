package com.example.foodapp.ui.screen.food

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.foodapp.model.Food
import com.example.foodapp.ui.components.FoodCard
import com.example.foodapp.viewmodel.FoodViewModel
import com.google.gson.Gson
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun FoodListScreen(
    navController: NavController,
    foodViewModel: FoodViewModel
) {
    val foodList by foodViewModel.foodList.collectAsState()
    val isLoading by foodViewModel.isLoading.collectAsState()
    val error by foodViewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        foodViewModel.searchFood("Chicken")
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Food List", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (error != null) {
            Text(text = error ?: "Unknown error", color = MaterialTheme.colorScheme.error)
        } else {
            LazyColumn {
                items(foodList) { food ->
                    FoodCard(food = food) {
                        val encoded = URLEncoder.encode(Gson().toJson(food), StandardCharsets.UTF_8.toString())
                        navController.navigate("detail/$encoded")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
