package ru.vk.myproject.repository

import android.content.Context
import androidx.lifecycle.MutableLiveData
import ru.vk.myproject.R
import ru.vk.myproject.interfeses.SettingsRepository
import ru.vk.myproject.storage.ThemeSharePreferences
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(context: Context) : SettingsRepository {


    private val themePreferences: ThemeSharePreferences = ThemeSharePreferences.create(context)
    val checkTheme = MutableLiveData<Boolean>()

    override suspend fun themeColorSelection(theme: Int) {
        themePreferences.storeTheme(theme)
        checkTheme()
    }

    override suspend fun checkTheme() {
        if (themePreferences.theme == R.style.AppTheme_Light)
            checkTheme.value = true
        else
            checkTheme.value = false
    }


}