package ru.vk.myproject.viewmodel.server

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okio.IOException
import ru.vk.myproject.dto.UserKtorUiState
import ru.vk.myproject.repository.server.UserKtorRepositoryImp
import javax.inject.Inject

@HiltViewModel
class UsersKtorViewModel @Inject constructor(private val repository: UserKtorRepositoryImp) : ViewModel() {

    private val _uiState = MutableStateFlow<UserKtorUiState>(UserKtorUiState.Loading)
    val uiState: StateFlow<UserKtorUiState> = _uiState.asStateFlow()

    fun getAllUsers(){
        viewModelScope.launch {
            _uiState.value = UserKtorUiState.Loading
            try {
                val listUsers = repository.getAllUsers()
                _uiState.value = UserKtorUiState.Success(listUsers)

            }catch (e: IOException){
                _uiState.value = UserKtorUiState.Error("Ошибка загрузки данных")
                e.printStackTrace()
            }
        }
    }

    suspend fun deleteUserById(id: Int): Boolean{
        return repository.deleteUserById(id)
    }
}