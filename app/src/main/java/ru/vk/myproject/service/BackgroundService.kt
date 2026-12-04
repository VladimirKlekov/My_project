package ru.vk.myproject.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class BackgroundService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    companion object {
        const val ACTION_FROM_BG_SERVICE = "com.example.app.ACTION_FROM_BG_SERVICE"

        const val EXTRA_INPUT_DATA = "EXTRA_INPUT_DATA"
        const val EXTRA_OUTPUT_DATA = "EXTRA_OUTPUT_DATA"
    }

    override fun onCreate() {
        super.onCreate()
        sendMessageToFragment("Background service создан\n")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        sendMessageToFragment("Background service запущен\n")

        val data = intent?.getStringExtra(EXTRA_INPUT_DATA)
        serviceScope.launch {
            getData(data)
            stopSelf(startId)
        }

        return START_STICKY
    }

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    private fun sendMessageToFragment(message: String) {
        val intent = Intent(ACTION_FROM_BG_SERVICE).apply {
            putExtra(EXTRA_OUTPUT_DATA, message)
            setPackage(packageName)
        }
        sendBroadcast(intent)
    }

    private suspend fun getData(data: String?) {
        delay(3000.milliseconds)
        sendMessageToFragment("Background service: данные $data отправлены\n")
    }

    override fun onDestroy() {
        super.onDestroy()
        sendMessageToFragment("Background service остановлен\n")
        serviceScope.cancel()
    }

}