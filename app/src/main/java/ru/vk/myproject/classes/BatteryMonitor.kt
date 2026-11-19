package ru.vk.myproject.classes

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import ru.vk.myproject.dto.BatteryState

class BatteryMonitor(
    private val context: Context,
    private val onBatteryChanged: (BatteryState) -> Unit
): DefaultLifecycleObserver {
    private val receiver = object : BroadcastReceiver(){
        override fun onReceive(p0: Context?, intent: Intent?) {

            if (intent?.action == Intent.ACTION_BATTERY_CHANGED) {
                val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
                val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
                val percentage = if (level != -1 && scale != -1) {
                    (level * 100 / scale.toFloat()).toInt()
                } else {
                    0
                }

                val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
                val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                        status == BatteryManager.BATTERY_STATUS_FULL

                val chargePlug = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1)
                val isUsb = chargePlug == BatteryManager.BATTERY_PLUGGED_USB
                val isAc = chargePlug == BatteryManager.BATTERY_PLUGGED_AC

                // Отправляю готовый объект во фрагмент
                onBatteryChanged(BatteryState(percentage, isCharging, isUsb, isAc))
            }
        }
    }

    // автоматом регистрирую с помощью кода, когда экран становится активным
    override fun onResume(owner: LifecycleOwner) {
        val filter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        context.registerReceiver(receiver, filter)
    }

    // снимаю регистрацию, когда экран сворачивается
    override fun onPause(owner: LifecycleOwner) {
        context.unregisterReceiver(receiver)
    }
}