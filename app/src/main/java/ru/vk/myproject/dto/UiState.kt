package ru.vk.myproject.dto

sealed interface UserUiState {
    data object Loading : UserUiState
    data class Success(val user: UserTest) : UserUiState
    data class Error(val message: String) : UserUiState
}