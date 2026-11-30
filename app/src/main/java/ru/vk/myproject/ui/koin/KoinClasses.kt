package ru.vk.myproject.ui.koin

import androidx.lifecycle.ViewModel


class KoinService() {
    fun text(): String = "Koin работает"
}

class KoinRepository(private val koinService: KoinService) {
    fun getText(): String = koinService.text()

}

class KoinViewModel(private val repository: KoinRepository) : ViewModel() {
    val newText = repository.getText()
}