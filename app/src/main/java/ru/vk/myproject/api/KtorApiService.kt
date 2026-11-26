package ru.vk.myproject.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.vk.myproject.dto.Test
import ru.vk.myproject.dto.TokenKtor
import ru.vk.myproject.dto.UserKtor


interface KtorApiService {
    @POST("/test")
    suspend fun getTestEnableServer(@Body test:Test): Test

    @POST("/users/add")
    suspend fun insertUser(@Body body: UserKtor): TokenKtor

    @DELETE("/users/delete{id}")
    suspend fun deleteUserById(@Path("id") id:Int): Response<Unit>

    @GET("/users")
    suspend fun getAllUser(): Response <List<UserKtor>>
}

