package ru.vk.myproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.repository.SettingsRepositoryImpl
import javax.inject.Inject


@HiltViewModel
class SettingsViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = SettingsRepositoryImpl(context)

    val checkTheme: LiveData<Boolean>
        get() = repository.checkTheme

    init {
        viewModelScope.launch {
            repository.checkTheme()
        }
    }

    fun themeColorSelection(theme:Int){
        viewModelScope.launch {
            repository.themeColorSelection(theme)
        }

    }
}