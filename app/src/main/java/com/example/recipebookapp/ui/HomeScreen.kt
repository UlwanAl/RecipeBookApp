package com.example.recipebookapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.recipebookapp.R
import com.example.recipebookapp.model.MealSummary

@Composable
fun HomeScreen(
    viewModel: RecipeViewModel = viewModel(),
    onMealClick: (String) -> Unit // Fungsi ini akan digunakan untuk navigasi ke detail nanti
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 1. Memanggil Komponen Profil
        ProfileSection()

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Seafood Recipes", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        // 2. Logika Loading & Menampilkan Grid Kartu
        if (viewModel.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.mealList) { meal ->
                    MealCard(meal = meal, onClick = { onMealClick(meal.id) })
                }
            }
        }
    }
}

// Komponen Profil Pengguna
@Composable
fun ProfileSection() {
    // State untuk mengontrol muncul/hilangnya pop-up dialog
    var showDialog by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { showDialog = true } // Area profil bisa diklik
            .padding(vertical = 8.dp)
    ) {
        // Memanggil gambar dari folder res/drawable
        Image(
            painter = painterResource(id = R.drawable.foto_profil), // Pastikan nama file gambarmu foto_profil
            contentDescription = "Foto Profil",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape) // Memotong gambar menjadi bulat
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(text = "Ulwan Althop", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = "G.211.24.0048/A1", color = Color.Gray, fontSize = 14.sp)
        }
    }

    // Memunculkan Pop-up Informasi Pengembang jika gambar/profil diklik
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                Text(text = "Tentang Pengembang", fontWeight = FontWeight.Bold)
            },
            text = {
                Text(
                    text = "Halo! Saya Ulwan Althop (NIM: G.211.24.0048/A1).\n\n" +
                            "Aplikasi RecipeBookApp ini adalah proyek tugas untuk mendemonstrasikan implementasi antarmuka menggunakan Jetpack Compose dan pengambilan data melalui Retrofit API."
                )
            },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Tutup")
                }
            }
        )
    }
}

// Komponen Kartu Resep (Beautiful UI)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealCard(meal: MealSummary, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            // Memuat Gambar dari Internet menggunakan Coil
            AsyncImage(
                model = meal.thumbnailUrl,
                contentDescription = meal.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            )

            Text(
                text = meal.name,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                maxLines = 2,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}