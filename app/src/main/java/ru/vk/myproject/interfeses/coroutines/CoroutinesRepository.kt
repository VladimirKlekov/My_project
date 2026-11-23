package ru.vk.myproject.interfeses.coroutines

import ru.vk.myproject.dto.UserTest

interface CoroutinesRepository {
    suspend fun getUserDispatchersIO(userId: Int): UserTest
    suspend fun getUserDispatchersDefault(userId: Int): UserTest
    suspend fun getUserDispatchersUnconfined(userId: Int): UserTest
}