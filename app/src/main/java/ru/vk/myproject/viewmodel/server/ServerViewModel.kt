package ru.vk.myproject.viewmodel.server

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.dto.Test
import ru.vk.myproject.repository.server.ServerRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ServerViewModel@Inject constructor(
    private val repository: ServerRepositoryImpl
) : ViewModel() {

    suspend fun test(): Result<Test> {

            return repository.getTest()


    }

    suspend fun ip(): String? {
        return repository.getLocalIpAddress()
    }
}