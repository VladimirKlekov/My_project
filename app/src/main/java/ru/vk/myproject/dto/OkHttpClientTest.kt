package ru.vk.myproject.dto

data class OkHttpClientTest(
    val nameClient: String,
    val request: String,
    val headerAuthorization: String,
    val headerServer: String,
    val responseCode: String,
    val responseMessage:String,
    val responseBody: String,
    val cacheResponse: String,
    val networkResponse: String,
    val cacheHitCount: String,
    val cacheSize: String,
    val cacheUrl: String
)
