package com.example.rustore

data class AppItem(
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: String,
    val iconUrl: String,
    val screenshots: List<String>,
    val fullDescription: String,
    val downloadResName: String
)

val appList = listOf(
    AppItem(
        name = "Госуслуги",
        developer = "Минцифры России",
        category = "Государственные",
        ageRating = "0+",
        iconUrl = R.drawable.ic_gosuslugi.toString(),
        screenshots = listOf(
            R.drawable.gos_screen1.toString(),
            R.drawable.gos_screen2.toString()
        ),
        fullDescription = "Госуслуги — это проще, чем кажется.",
        downloadResName = "test"
    ),
    AppItem(
        name = "СберБанк",
        developer = "Сбер",
        category = "Финансы",
        ageRating = "6+",
        iconUrl = R.drawable.ic_sber.toString(),
        screenshots = listOf(
            R.drawable.sber_screen1.toString(),
            R.drawable.sber_screen2.toString()
        ),
        fullDescription = "Онлайн-банк №1 в России.",
        downloadResName = "test"
    ),
    AppItem(
        name = "Почта России",
        developer = "АО Почта России",
        category = "Инструменты",
        ageRating = "0+",
        iconUrl = R.drawable.ic_post.toString(),
        screenshots = listOf(
            R.drawable.post_screen1.toString(),
            R.drawable.post_screen2.toString()
        ),
        fullDescription = "Официальное приложение Почты России.",
        downloadResName = "test"
    ),
    AppItem(
        name = "PUBG Mobile",
        developer = "Level Infinite",
        category = "Игры",
        ageRating = "16+",
        iconUrl = R.drawable.ic_pubg.toString(),
        screenshots = listOf(
            R.drawable.pubg_screen1.toString(),
            R.drawable.pubg_screen2.toString()
        ),
        fullDescription = "Королевская битва на мобильном.",
        downloadResName = "test"
    ),
    AppItem(
        name = "Яндекс Go",
        developer = "Yandex Apps",
        category = "Транспорт",
        ageRating = "3+",
        iconUrl = R.drawable.ic_yandex.toString(),
        screenshots = listOf(
            R.drawable.yan_screen1.toString(),
            R.drawable.yan_screen2.toString()
        ),
        fullDescription = "Такси, доставка, транспорт и еда.",
        downloadResName = "test"
    )
)