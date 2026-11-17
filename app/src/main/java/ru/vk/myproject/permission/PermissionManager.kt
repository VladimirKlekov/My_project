package ru.vk.myproject.permission

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.result.ActivityResultCaller
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

class PermissionManager (
    caller: ActivityResultCaller,
    private val context: Context
) {
    private var onResultCallback: ((isAllGranted: Boolean, deniedList: List<String>) -> Unit)? = null

    private val launcher = caller.registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissionsMap ->
        val denied = permissionsMap.filterValues { !it }.keys.toList()
        onResultCallback?.invoke(denied.isEmpty(), denied)
    }

    /**
     * Запрос одного или нескольких разрешений
     */
    fun request(
        vararg permissions: String,
        onResult: (isAllGranted: Boolean, deniedList: List<String>) -> Unit
    ) {
        // Проверяем, не выданы ли уже все разрешения
        val notGranted = permissions.filter {
            ContextCompat.checkSelfPermission(context, it) != PackageManager.PERMISSION_GRANTED
        }

        if (notGranted.isEmpty()) {
            onResult(true, emptyList())
            return
        }

        this.onResultCallback = onResult
        launcher.launch(notGranted.toTypedArray())
    }

    /**
     * Открытие настроек приложения (если пользователь нажал "Больше не спрашивать")
     */
    fun openAppSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", context.packageName, null)
        }
        context.startActivity(intent)
    }
}