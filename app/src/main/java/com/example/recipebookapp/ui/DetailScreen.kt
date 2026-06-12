package com.example.recipebookapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    mealId: String,
    viewModel: RecipeViewModel = viewModel(),
    onNavigateBack: () -> Unit
) {
    // Memanggil API saat halaman ini pertama kali dibuka
    LaunchedEffect(mealId) {
        viewModel.fetchMealDetail(mealId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recipe Detail") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (viewModel.isDetailLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            val meal = viewModel.selectedMealDetail
            if (meal != null) {
                Column(
                    modifier = Modifier
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Gambar Makanan Full Lebar
                    AsyncImage(
                        model = meal.thumbnailUrl,
                        contentDescription = meal.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                    )

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = meal.name, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        Text(text = "Category: ${meal.category}", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 4.dp, bottom = 16.dp))

                        Text(text = "Instructions", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = meal.instructions, fontSize = 16.sp, lineHeight = 24.sp)
                    }
                }
            }
        }
    }
}