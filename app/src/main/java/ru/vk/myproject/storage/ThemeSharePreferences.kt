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

    val theme: String?
        get() = preferences.getString("ACCESS_TOKEN", null)

    fun storeAccessToken(accessToken: String) {
        preferences.edit().putString("ACCESS_TOKEN", accessToken).apply()
    }
}