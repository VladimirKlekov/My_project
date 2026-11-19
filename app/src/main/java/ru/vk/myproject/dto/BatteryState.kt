package ru.vk.myproject.dto

data class BatteryState(
    val percentage: Int,
    val isCharging: Boolean,
    val isUsbCharge: Boolean,
    val isAcCharge: Boolean
)