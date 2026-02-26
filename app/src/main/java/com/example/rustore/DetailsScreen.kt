package com.example.rustore

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun DetailsScreen(
    appName: String?,
    onBack: () -> Unit,
    onScreenshotClick: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    // Инициализация нашего обновленного установщика
    val installer = remember { AppInstaller(context) }

    // Состояние индикатора загрузки
    var isDownloading by remember { mutableStateOf(false) }

    val app = appList.find { it.name == appName }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Назад", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Блок основной информации
        Row(verticalAlignment = Alignment.CenterVertically) {
            val imageResId = context.resources.getIdentifier(app?.iconUrl, "drawable", context.packageName)

            AsyncImage(
                model = if (imageResId != 0) imageResId else app?.iconUrl,
                contentDescription = "Иконка ${app?.name}",
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = app?.name ?: "", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(text = app?.developer ?: "", fontSize = 14.sp, color = Color.Gray)
                Text(text = "${app?.category} • ${app?.ageRating}", fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- ЛОГИКА УСТАНОВКИ ---
        if (isDownloading) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(8.dp))
                // Теперь это просто формальность, так как файл копируется мгновенно
                Text("Подготовка к установке...", fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
            }
        } else {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    // 1. Проверка разрешений (API 26+)
                    val canInstall = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        context.packageManager.canRequestPackageInstalls()
                    } else {
                        true
                    }

                    if (!canInstall) {
                        Toast.makeText(context, "Разрешите установку в настройках", Toast.LENGTH_LONG).show()
                        val intent = Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
                            data = Uri.parse("package:${context.packageName}")
                        }
                        context.startActivity(intent)
                    } else {
                        scope.launch {
                            isDownloading = true
                            try {
                                // ПРЕОБРАЗОВАНИЕ: Имя "test" из JSON -> ID ресурса R.raw.test
                                val resId = context.resources.getIdentifier(
                                    app?.downloadResName, // Поле из твоего нового JSON
                                    "raw",
                                    context.packageName
                                )

                                if (resId != 0) {
                                    // Запуск установки локального файла
                                    installer.installApp(resId)
                                } else {
                                    Toast.makeText(context, "Файл не найден в ресурсах", Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                Log.e("AppInstaller", "Ошибка: ${e.message}")
                                Toast.makeText(context, "Ошибка при открытии файла", Toast.LENGTH_SHORT).show()
                            } finally {
                                isDownloading = false
                            }
                        }
                    }
                }
            ) {
                Text("Установить")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Скриншоты
        Text(text = "Скриншоты", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(app?.screenshots ?: emptyList()) { url ->
                val screenResId = context.resources.getIdentifier(url, "drawable", context.packageName)
                Card(
                    modifier = Modifier
                        .size(width = 180.dp, height = 320.dp)
                        .clickable {
                            val encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8.toString())
                            onScreenshotClick(encodedUrl)
                        },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    AsyncImage(
                        model = if (screenResId != 0) screenResId else url,
                        contentDescription = "Скриншот",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Описание
        Text(text = "Описание", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = app?.fullDescription ?: "",
            fontSize = 15.sp,
            lineHeight = 22.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}