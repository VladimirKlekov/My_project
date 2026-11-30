package ru.vk.myproject.api

import retrofit2.http.GET

interface HelloWorldApi {
    @GET("helloworld.txt")
    suspend fun getHelloWorld(): okhttp3.ResponseBody
}