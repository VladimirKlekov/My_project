package ru.vk.myproject.viewmodel.coroutines

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okio.IOException
import ru.vk.myproject.dto.UserUiState
import ru.vk.myproject.repository.coroutines.CoroutinesRepositoryImpl
import javax.inject.Inject


@HiltViewModel
class CoroutinesViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context){
    private val repository = CoroutinesRepositoryImpl()

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()


    fun getUserDispatchersIO(userId: Int){
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val user = repository.getUserDispatchersIO(userId)
                _uiState.value = UserUiState.Success(user)

            }catch (e: IOException){
                e.printStackTrace()
                _uiState.value = UserUiState.Error("Ошибка загрузки данных")
            }
        }
    }

    fun getUserDispatchersDefault(userId: Int){
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val user = repository.getUserDispatchersDefault(userId)
                _uiState.value = UserUiState.Success(user)

            }catch (e: IOException){
                e.printStackTrace()
                _uiState.value = UserUiState.Error("Ошибка загрузки данных")
            }
        }
    }

    fun getUserDispatchersUnconfined(userId: Int){
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val user = repository.getUserDispatchersUnconfined(userId)
                _uiState.value = UserUiState.Success(user)

            }catch (e: IOException){
                e.printStackTrace()
                _uiState.value = UserUiState.Error("Ошибка загрузки данных")
            }
        }
    }


}