package ru.vk.myproject.api

import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiClient(
    context: Context,
    private val client: OkHttpClient,
    private val port: Int = 8080
) {
    private val appContext = context.applicationContext
    private var currentUrl: String? = null
    private var cachedService: KtorApiService? = null

    fun getService(): KtorApiService {
        val ip = getDeviceIpAddress(appContext) ?: "127.0.0.1"
        val baseUrl = "http://$ip:$port/"

        if (cachedService == null || currentUrl != baseUrl) {
            currentUrl = baseUrl
            cachedService = Retrofit.Builder()
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .baseUrl(baseUrl)
                .build()
                .create(KtorApiService::class.java)
        }

        return cachedService!!
    }
}