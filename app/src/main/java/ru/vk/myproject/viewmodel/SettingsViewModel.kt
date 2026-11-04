package ru.vk.myproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import ru.vk.myproject.repository.SettingsRepositoryImpl

class SettingsViewModel(
    context: Application
) : AndroidViewModel(context) {
    private val repository = SettingsRepositoryImpl()

    fun themeColorSelection(nameTheme: String){

    }
}