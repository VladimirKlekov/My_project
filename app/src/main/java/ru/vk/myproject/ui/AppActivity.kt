package ru.vk.myproject.ui

import android.Manifest
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ActivityAppBinding
import ru.vk.myproject.permission.PermissionManager
import ru.vk.myproject.storage.ThemeSharePreferences

@AndroidEntryPoint
class AppActivity : AppCompatActivity() {
    private var _binding: ActivityAppBinding? = null
    private val binding
        get() = _binding!!

    private lateinit var themePreferences: ThemeSharePreferences
    private lateinit var permissionManager: PermissionManager


    override fun onCreate(savedInstanceState: Bundle?) {
        themePreferences = ThemeSharePreferences.create(this)
        setTheme(themePreferences.theme)

        super.onCreate(savedInstanceState)
        _binding = ActivityAppBinding.inflate(layoutInflater)
        setContentView(binding.root)
        permission()
        hideNavigationViewInFragments()

    }

    @SuppressLint("InlinedApi")
    private fun permission() {
        permissionManager = PermissionManager(this, this)

        permissionManager.request(
            Manifest.permission.FOREGROUND_SERVICE,
            Manifest.permission.FOREGROUND_SERVICE_DATA_SYNC,
            Manifest.permission.CAMERA,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.READ_MEDIA_IMAGES,
            Manifest.permission.READ_MEDIA_VIDEO,
            Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED,
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.WRITE_CONTACTS,
            Manifest.permission.GET_ACCOUNTS,
            Manifest.permission.SCHEDULE_EXACT_ALARM,
            Manifest.permission.USE_EXACT_ALARM,
            Manifest.permission.VIBRATE,
            Manifest.permission.POST_NOTIFICATIONS,
            Manifest.permission.INTERNET,
            Manifest.permission.ACCESS_NETWORK_STATE,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION

        ) { isAllGranted, deniedList ->
            if (isAllGranted) {
                // Все разрешения получены
            } else {
                // Обработка отказа (deniedList содержит список невыданных прав)
//                showRationaleOrSettings(deniedList)
            }
        }
    }


    private fun showRationaleOrSettings(denied: List<String>) {
        // Если система больше не показывает диалог, отправляем в настройки
        val permanentlyDenied = denied.any { !shouldShowRequestPermissionRationale(it) }
        if (permanentlyDenied) {
            permissionManager.openAppSettings()
        }
    }

    private fun hideNavigationViewInFragments() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.serviceFragment,
                R.id.rxJavaFragment,
                R.id.koinFragment,
                R.id.okhttpRetrofitFragment,
                R.id.usersKtorFragment,
                R.id.serverFragment,
                R.id.coroutinesFragment,
                R.id.compassFragment,
                R.id.openFreeMapFragment,
                R.id.mapsFragment,
                R.id.BRUsbFragment,
                R.id.broadcastReceiveFragment,
                R.id.downloadFileFragment,
                R.id.audioFragment,
                R.id.videoFragment,
                R.id.videosFragment,
                R.id.imageFragment,
                R.id.alarmFragment,
                R.id.calendarFragment,
                R.id.imagesFragment,
                R.id.mediaFilesFragment,
                R.id.contactFragment,
                R.id.addContactFragment,
                R.id.editContactFragment,
                R.id.settingsFragment,
                R.id.contentProviderMenuFragment,
                R.id.contactsFragment
                    -> {
                    binding.appDrawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED)
                }

                else -> {
                    binding.appDrawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}