package ru.vk.myproject.interfeses.server

import kotlinx.coroutines.flow.Flow
import ru.vk.myproject.api.KtorApiService
import ru.vk.myproject.dto.Test
import ru.vk.myproject.dto.UserKtor

interface ServerRepository {

    suspend fun getTest(): Result<Test>
    fun getAllUsers(): Flow<List<UserKtor>>
    suspend fun insertUser(userKtor: UserKtor)
    suspend fun updateUser(userKtor: UserKtor)
    suspend fun deleteUser(userKtor: UserKtor)
    suspend fun getUserById(userId: Int): UserKtor?
     suspend fun getLocalIpAddress(): String?
}