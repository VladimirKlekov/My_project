package ru.vk.myproject.interfeses.server

import androidx.lifecycle.MutableLiveData
import ru.vk.myproject.dto.UserKtor

interface UserKtorRepository {
    suspend fun getAllUsers(): List<UserKtor>
    suspend fun deleteUserById(id: Int): Boolean
}