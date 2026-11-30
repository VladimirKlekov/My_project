package ru.vk.myproject.interfeses.okhttpRetrofit

import okhttp3.OkHttpClient
import ru.vk.myproject.dto.OkHttpClientTest
import ru.vk.myproject.dto.TokenKtor

interface OkhttpRetrofitRepository {
    suspend fun createOkHttpClient(): Result<OkHttpClientTest>
    suspend fun createOkHttpClientRetrofit(): Result<String>
}