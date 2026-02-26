plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.rustore"
    compileSdk = 36 // Исправлено: просто число без лишних функций

    defaultConfig {
        applicationId = "com.example.rustore"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // Навигация
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Загрузка картинок (Coil)
    implementation("io.coil-kt:coil-compose:2.4.0")

    // Сериализация JSON (Оставь, если используешь, но для Retrofit нам нужен GSON ниже)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")

    // --- СЕТЬ (RETROFIT) ---
    // Сама библиотека для запросов
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Конвертер, чтобы превращать JSON с jsonbin в объекты Kotlin
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
}