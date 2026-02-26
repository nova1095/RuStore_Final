package com.example.rustore

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header

interface ApiService {
    @GET("v3/b/698cd675d0ea881f40b2e49d?meta=false")
    suspend fun getApps(
        @Header("X-Master-Key") apiKey: String = "\$2a\$10\$ncstarfhCKCVv0K4aP0lEOw3mpAtkOzo3n1WA3LyOWt757TWcyLWS"
    ): List<AppItem>
}

object RetrofitClient {
    private const val BASE_URL = "https://api.jsonbin.io/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}