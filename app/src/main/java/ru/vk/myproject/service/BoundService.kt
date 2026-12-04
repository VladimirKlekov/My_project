package ru.vk.myproject.service

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import kotlin.random.Random

class BoundService: Service() {
    private val binder = LocalBinder()

    inner class LocalBinder : Binder() {
        fun getService(): BoundService = this@BoundService
    }
    override fun onBind(intent: Intent?): IBinder? {
        return binder
    }

    fun getRandomNumber(): Int {
        return Random.nextInt(1, 100)
    }

    fun processText(input: String): String {
        return "Сервис обработал: ${input.uppercase()}"
    }
}