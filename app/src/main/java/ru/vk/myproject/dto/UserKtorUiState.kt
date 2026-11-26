package ru.vk.myproject.dto

sealed interface UserKtorUiState {
    data object Loading : UserKtorUiState
    data class Success(val userList: List<UserKtor>) : UserKtorUiState
    data class Error(val message: String) : UserKtorUiState
}