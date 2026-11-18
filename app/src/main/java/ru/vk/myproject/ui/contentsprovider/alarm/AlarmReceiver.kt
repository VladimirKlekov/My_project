package ru.vk.myproject.ui.contentsprovider.alarm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import android.media.Ringtone
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

class AlarmReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_STOP_ALARM = "ACTION_STOP_ALARM"
        private const val NOTIFICATION_ID = 1001
        private var currentRingtone: Ringtone? = null
    }

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action == ACTION_STOP_ALARM) {
            stopAlarm(context)
            return
        }

        currentRingtone?.stop()
        val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
            ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        currentRingtone = RingtoneManager.getRingtone(context, alarmUri)?.apply {
            play()
        }

        showNotification(context)
    }

    private fun stopAlarm(context: Context) {
        currentRingtone?.stop()
        currentRingtone = null


        val notificationManager = ContextCompat.getSystemService(
            context,
            NotificationManager::class.java
        )
        notificationManager?.cancel(NOTIFICATION_ID)
    }

    private fun showNotification(context: Context) {
        val channelId = "alarm_channel"
        val notificationManager = ContextCompat.getSystemService(
            context,
            NotificationManager::class.java
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Будильник",
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager?.createNotificationChannel(channel)
        }

        // Создаем Intent для кнопки "Выключить"
        val stopIntent = Intent(context, AlarmReceiver::class.java).apply {
            action = ACTION_STOP_ALARM
        }
        val stopPendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Будильник")
            .setContentText("Вставай!!!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOngoing(true) // Запрещает смахнуть уведомление, пока будильник не выключен
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                "Выключить",
                stopPendingIntent
            )
            .build()

        notificationManager?.notify(NOTIFICATION_ID, notification)
    }
}