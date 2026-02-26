package com.example.rustore

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

/**
 * Экран приветствия (Onboarding).
 * Первый экран, который видит пользователь при запуске приложения.
 */
@Composable
fun OnboardingScreen(onEnterClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Акцентный заголовок в стиле бренда
        Text(
            text = "RuStore",
            style = MaterialTheme.typography.displayLarge,
            fontSize = 48.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Приветственное сообщение
        Text(
            text = "Добро пожаловать!",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Кнопка входа, запускающая навигацию на витрину
        Button(
            onClick = onEnterClick,
            modifier = Modifier.padding(horizontal = 32.dp).height(48.dp)
        ) {
            Text(text = "На витрину", fontSize = 16.sp)
        }
    }
}