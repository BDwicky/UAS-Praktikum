package com.example.foodapp.repository

import com.example.foodapp.data.remote.ApiService
import com.example.foodapp.model.Food

class Repository(private val api: ApiService) {
    suspend fun searchFood(query: String): List<Food> {
        val response = api.searchMeals(query)
        return response.meals?.map {
            Food(
                id = it.id,
                name = it.name,
                category = it.category ?: "",
                area = it.area ?: "",
                instructions = it.instructions ?: "",
                imageUrl = it.imageUrl ?: ""
            )
        } ?: emptyList()
    }
}
