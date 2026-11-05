package ru.vk.myproject.storage

import android.content.Context
import android.content.SharedPreferences

class ThemeSharePreferences private constructor(){
    private lateinit var preferences: SharedPreferences

    companion object {
        private val PREFERENCE_FILE_NAME = "THEME_PREFERENCES"
        fun create(context: Context): ThemeSharePreferences {
            val appPreferences = ThemeSharePreferences()
            appPreferences.preferences = context.getSharedPreferences(PREFERENCE_FILE_NAME, 0)
            return appPreferences
        }
    }


    val theme: Int
        get() = preferences.getInt("SELECTED_THEME", 0)

    fun storeTheme(theme:Int) {
        preferences.edit().putInt("SELECTED_THEME", theme).apply()
    }
}