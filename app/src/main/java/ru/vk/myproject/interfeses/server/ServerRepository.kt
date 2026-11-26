package ru.vk.myproject.interfeses.server

import ru.vk.myproject.dto.UserKtor

interface ServerRepository {

    suspend fun getTest(): String
    suspend fun insertUser(userKtor: UserKtor)
    suspend fun getLocalIpAddress(): String?
}