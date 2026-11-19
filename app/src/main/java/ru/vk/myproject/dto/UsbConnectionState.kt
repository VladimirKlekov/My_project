package ru.vk.myproject.dto

data class UsbConnectionState(
    val isConnected: Boolean = false,
    val deviceName: String? = null
)
