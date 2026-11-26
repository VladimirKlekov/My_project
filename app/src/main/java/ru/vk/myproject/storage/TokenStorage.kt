package ru.vk.myproject.storage

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenStorage @Inject constructor(
    @ApplicationContext context: Context) {
    private val prefs = context.getSharedPreferences("token_ktor_prefs", Context.MODE_PRIVATE)

    fun saveAccessToken(token: String) {
        prefs.edit { putString("access_token", token) }
    }

    fun getAccessToken(): String? {
        return prefs.getString("access_token", null)
    }

    fun clear() {
        prefs.edit { remove("access_token") }
    }
}