package ru.vk.myproject.api

import android.content.Context
import android.net.ConnectivityManager
import java.net.Inet4Address

fun getDeviceIpAddress(context: Context): String? {
    val connectivityManager =
        context.getSystemService(ConnectivityManager::class.java) ?: return null
    val activeNetwork = connectivityManager.activeNetwork ?: return null
    val linkProperties = connectivityManager.getLinkProperties(activeNetwork) ?: return null

    for (linkAddress in linkProperties.linkAddresses) {
        val address = linkAddress.address
        if (!address.isLoopbackAddress && address is Inet4Address) {
            return address.hostAddress
        }
    }
    return null
}