package ru.vk.myproject.interfeses

interface SettingsRepository {

    suspend fun themeColorSelection(theme:Int)
    suspend fun checkTheme()
}