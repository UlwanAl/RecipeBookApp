package com.example.recipebookapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipebookapp.model.MealSummary
import com.example.recipebookapp.network.RetrofitClient
import kotlinx.coroutines.launch

class RecipeViewModel : ViewModel() {
    // Menyimpan daftar resep
    var mealList by mutableStateOf<List<MealSummary>>(emptyList())
        private set

    // Menyimpan status loading
    var isLoading by mutableStateOf(false)
        private set

    init {
        fetchMeals()
    }

    private fun fetchMeals() {
        viewModelScope.launch {
            isLoading = true
            try {
                // Memanggil API Retrofit (Kategori Seafood)
                val response = RetrofitClient.instance.getMealsByCategory("Seafood")
                mealList = response.meals ?: emptyList()
            } catch (e: Exception) {
                // Biarkan kosong untuk sementara (error handling)
            } finally {
                isLoading = false
            }
        }
    }
    // Menyimpan detail resep yang sedang dipilih
    var selectedMealDetail by mutableStateOf<com.example.recipebookapp.model.MealDetail?>(null)
        private set

    // Menyimpan status loading khusus halaman detail
    var isDetailLoading by mutableStateOf(false)
        private set

    // Fungsi untuk memanggil API Lookup berdasarkan ID Makanan
    fun fetchMealDetail(id: String) {
        viewModelScope.launch {
            isDetailLoading = true
            try {
                val response = RetrofitClient.instance.getMealById(id)
                // Mengambil item pertama dari daftar (karena ID unik, hasilnya pasti 1)
                selectedMealDetail = response.meals?.firstOrNull()
            } catch (e: Exception) {
                // Penanganan error bisa ditambahkan di sini nanti
            } finally {
                isDetailLoading = false
            }
        }
    }
}