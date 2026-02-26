package com.example.rustore

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun ShowcaseScreen(
    selectedCategory: String?,
    onAppClick: (String) -> Unit,
    onCategoryClick: () -> Unit
) {
    var apps by remember { mutableStateOf<List<AppItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorText by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            apps = RetrofitClient.instance.getApps()
        } catch (e: Exception) {
            errorText = "Ошибка сети: ${e.localizedMessage}"
        } finally {
            isLoading = false
        }
    }

    val filteredApps = if (selectedCategory != null) {
        apps.filter { it.category == selectedCategory }
    } else {
        apps
    }

    Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Витрина", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Button(onClick = onCategoryClick) {
                Text(selectedCategory ?: "Категории")
            }
        }

        errorText?.let {
            Text(text = it, color = Color.Red, modifier = Modifier.padding(vertical = 8.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredApps) { app ->
                    AppRow(app = app, onAppClick = { onAppClick(app.name) })
                }
            }
        }
    }
}

@Composable
fun AppRow(app: AppItem, onAppClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onAppClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            // Логика поиска иконки в drawable
            val context = LocalContext.current
            val imageResId = context.resources.getIdentifier(app.iconUrl, "drawable", context.packageName)

            AsyncImage(
                model = if (imageResId != 0) imageResId else app.iconUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp)), // Красивое скругление как в RuStore
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(text = app.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = app.developer, color = Color.Gray, fontSize = 14.sp)
                Text(text = "${app.category} • ${app.ageRating}", fontSize = 12.sp)
            }
        }
    }
}