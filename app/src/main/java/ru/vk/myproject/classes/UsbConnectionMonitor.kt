package ru.vk.myproject.classes

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.usb.UsbManager
import android.os.Build
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import ru.vk.myproject.dto.UsbConnectionState

class UsbConnectionMonitor(
    private val context: Context,
    private val onStateChanged: (UsbConnectionState) -> Unit
) : DefaultLifecycleObserver {

    private val usbManager = context.getSystemService(Context.USB_SERVICE) as UsbManager

    private val usbReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            when (intent?.action) {
                UsbManager.ACTION_USB_DEVICE_ATTACHED,
                UsbManager.ACTION_USB_DEVICE_DETACHED -> checkConnectedUsbDevices()
            }
        }
    }

    override fun onResume(owner: LifecycleOwner) {
        val filter = IntentFilter().apply {
            addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED)
            addAction(UsbManager.ACTION_USB_DEVICE_DETACHED)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.registerReceiver(
                usbReceiver,
                filter,
                Context.RECEIVER_NOT_EXPORTED
            ) //Context.RECEIVER_NOT_EXPORTED запрет доступа другим
        } else {
            context.registerReceiver(usbReceiver, filter)
        }

        checkConnectedUsbDevices()
    }

    override fun onPause(owner: LifecycleOwner) {
        super.onPause(owner)
        context.unregisterReceiver(usbReceiver)
    }

    private fun checkConnectedUsbDevices() {
        val deviceList = usbManager.deviceList
        val firstDevice = deviceList.values.firstOrNull()

        if (firstDevice != null) {
            val name = firstDevice.productName ?: firstDevice.deviceName
            onStateChanged(UsbConnectionState(isConnected = true, deviceName = name))
        } else {
            onStateChanged(UsbConnectionState(isConnected = false, deviceName = null))
        }
    }

}
