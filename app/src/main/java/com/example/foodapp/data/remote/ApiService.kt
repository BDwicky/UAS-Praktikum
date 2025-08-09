package com.example.foodapp.data.remote

import com.example.foodapp.model.FoodResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String): FoodResponse
}
