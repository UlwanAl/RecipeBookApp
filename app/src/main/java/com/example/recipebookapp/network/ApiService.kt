package com.example.recipebookapp.network

import com.example.recipebookapp.model.MealDetailResponse
import com.example.recipebookapp.model.MealListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    // Endpoint untuk mendapatkan daftar makanan berdasarkan kategori (contoh: Seafood)
    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String = "Seafood"
    ): MealListResponse

    // Endpoint untuk mendapatkan detail lengkap makanan berdasarkan ID uniknya
    @GET("lookup.php")
    suspend fun getMealById(
        @Query("i") mealId: String
    ): MealDetailResponse
}