package com.example.foodapp.ui.screen.food

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberImagePainter
import com.example.foodapp.model.Food

@Composable
fun FoodDetailScreen(food: Food) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Image(
            painter = rememberImagePainter(data = food.imageUrl),
            contentDescription = food.name,
            modifier = Modifier.fillMaxWidth().height(200.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(food.name, style = MaterialTheme.typography.headlineMedium)
        Text("Category: ${food.category}")
        Text("Area: ${food.area}")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Instructions:", style = MaterialTheme.typography.titleMedium)
        Text(food.instructions)
    }
}
