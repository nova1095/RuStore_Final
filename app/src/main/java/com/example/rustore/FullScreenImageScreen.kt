package com.example.rustore

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FullScreenImageScreen(
    imageUrl: String?,
    onBack: () -> Unit
) {
    // 1. Декодируем полученную строку (ID ресурса или URL)
    val decodedUrl = imageUrl?.let { URLDecoder.decode(it, StandardCharsets.UTF_8.toString()) }

    // 2. Ищем приложение в AppData по этому скриншоту
    val app = appList.find { it.screenshots.contains(decodedUrl) }
    val screenshots = app?.screenshots ?: listOfNotNull(decodedUrl)

    // 3. Определяем, с какой картинки начать показ
    val initialPage = if (decodedUrl != null) screenshots.indexOf(decodedUrl).coerceAtLeast(0) else 0
    val pagerState = rememberPagerState(initialPage = initialPage) { screenshots.size }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        // Горизонтальный список (ТЗ №2)
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            pageSpacing = 16.dp
        ) { page ->
            val currentScreenshot = screenshots[page]
            AsyncImage(
                // ПРОВЕРКА: Если это ID из drawable (число), переводим в Int
                model = currentScreenshot.toIntOrNull() ?: currentScreenshot,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
        }

        // Кнопка закрытия (ТЗ №2)
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .statusBarsPadding()
                .padding(16.dp)
                .align(Alignment.TopStart)
                .background(Color.DarkGray.copy(alpha = 0.5f), MaterialTheme.shapes.small)
        ) {
            Text("✕", color = Color.White)
        }
    }
}