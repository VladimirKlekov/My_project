package ru.vk.myproject.api

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import android.content.Context
import android.net.ConnectivityManager
import okhttp3.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.vk.myproject.dto.Test
import java.net.Inet4Address



interface KtorApiService {
    @POST("/test")

    suspend fun getTestEnableServer(@Body test:Test): Test
//    @GET("users")
//    suspend fun getUsers(@Query("page") page: Int = 1): List<UserDto>
//
//    @GET("users/{id}")
//    suspend fun getUserById(@Path("id") id: Int): UserDto
//
//    @POST("users")
//    suspend fun createUser(@Body body: CreateUserRequest): UserDto
}

