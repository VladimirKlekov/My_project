package ru.vk.myproject.viewmodel.server

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.repository.server.ServerRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ServerViewModel@Inject constructor(
    private val repository: ServerRepositoryImpl
) : ViewModel() {

    val successfulRegistration: LiveData<Boolean>
        get() = repository.successfulRegistration

    suspend fun testServer(): String {
            return repository.getTest()
    }

    suspend fun getIp(): String? {
        return repository.getLocalIpAddress()
    }

    fun insertUser(userKtor: UserKtor){
        viewModelScope.launch {
            repository.insertUser(userKtor)
        }
    }
}