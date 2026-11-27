package ru.vk.myproject.interfeses.okhttpRetrofit

import ru.vk.myproject.dto.OkHttpClientTest

interface OkhttpRetrofitRepository {
    suspend fun createOkHttpClient(): Result<OkHttpClientTest>
}