package com.example.rustore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rustore.ui.theme.RuStoreCloneTheme
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RuStoreCloneTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "onboarding") {

                        // 1. Приветственный экран
                        composable("onboarding") {
                            OnboardingScreen(onEnterClick = {
                                navController.navigate("showcase") {
                                    popUpTo("onboarding") { inclusive = true }
                                }
                            })
                        }

                        // 2. Витрина приложений
                        composable("showcase?category={category}") { backStackEntry ->
                            val selectedCat = backStackEntry.arguments?.getString("category")
                            ShowcaseScreen(
                                selectedCategory = selectedCat,
                                onAppClick = { name -> navController.navigate("details/$name") },
                                onCategoryClick = {
                                    if (selectedCat != null) {
                                        navController.navigate("showcase") {
                                            popUpTo("showcase") { inclusive = true }
                                        }
                                    } else {
                                        navController.navigate("categories")
                                    }
                                }
                            )
                        }

                        // 3. Категории
                        composable("categories") {
                            CategoryScreen(
                                onCategorySelected = { categoryName ->
                                    navController.navigate("showcase?category=$categoryName") {
                                        popUpTo("showcase") { inclusive = true }
                                    }
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // 4. Карточка приложения
                        composable(
                            route = "details/{appName}",
                            arguments = listOf(navArgument("appName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val name = backStackEntry.arguments?.getString("appName")
                            DetailsScreen(
                                appName = name,
                                onBack = { navController.popBackStack() },
                                onScreenshotClick = { encodedUrl ->
                                    // Передаем закодированный URL на экран скриншотов
                                    navController.navigate("fullscreen/$encodedUrl")
                                }
                            )
                        }

                        // 5. Полноэкранные скриншоты (ТЗ №2)
                        composable(
                            route = "fullscreen/{url}",
                            arguments = listOf(navArgument("url") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val encodedUrl = backStackEntry.arguments?.getString("url")
                            // Декодируем URL перед показом
                            val decodedUrl = encodedUrl?.let {
                                URLDecoder.decode(it, StandardCharsets.UTF_8.toString())
                            }

                            FullScreenImageScreen(
                                imageUrl = decodedUrl,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
class InstallReceiver : android.content.BroadcastReceiver() {
    override fun onReceive(context: android.content.Context?, intent: android.content.Intent?) {
        val status = intent?.getIntExtra(android.content.pm.PackageInstaller.EXTRA_STATUS, -1)
        android.util.Log.d("AppInstaller", "Статус установки: $status")
    }
}