package ru.vk.myproject.application

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            // Включаем логирование ошибок Koin в Logcat
            androidLogger()
            // Передаем контекст приложения (нужен для работы с БД, SharedPreferences и т.д.)
            androidContext(this@App)
            // Регистрируем наши модули
            modules(appModuleKoin)
        }
    }
}