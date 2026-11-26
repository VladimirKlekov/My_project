package ru.vk.myproject.api

import retrofit2.http.Body
import retrofit2.http.POST
import ru.vk.myproject.dto.Test
import ru.vk.myproject.dto.TokenKtor
import ru.vk.myproject.dto.UserKtor


interface KtorApiService {
    @POST("/test")

    suspend fun getTestEnableServer(@Body test:Test): Test
//    @GET("users")
//    suspend fun getUsers(@Query("page") page: Int = 1): List<UserDto>
//
//    @GET("users/{id}")
//    suspend fun getUserById(@Path("id") id: Int): UserDto
//
    @POST("/users/add")
    suspend fun insertUser(@Body body: UserKtor): TokenKtor
}

