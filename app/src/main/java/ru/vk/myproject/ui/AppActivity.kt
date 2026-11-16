package ru.vk.myproject.ui


import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ActivityAppBinding
import ru.vk.myproject.storage.ThemeSharePreferences

@AndroidEntryPoint
class AppActivity : AppCompatActivity() {
    private var _binding: ActivityAppBinding? = null
    private val binding
        get() = _binding!!

    private lateinit var themePreferences: ThemeSharePreferences

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val readGranted = permissions[Manifest.permission.READ_CONTACTS] ?: false
            val writeGranted = permissions[Manifest.permission.WRITE_CONTACTS] ?: false
            val getAccountsGranted = permissions[Manifest.permission.GET_ACCOUNTS] ?: false

            when {
                readGranted && writeGranted && getAccountsGranted-> {
                    Toast.makeText(this, getString(R.string.permission_granted), Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this, getString(R.string.permission_denied), Toast.LENGTH_SHORT).show()
                }
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        themePreferences = ThemeSharePreferences.create(this)
        setTheme(themePreferences.theme)

        super.onCreate(savedInstanceState)
        _binding = ActivityAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        checkAndRequestContactsPermissions()
        hideNavigationViewInFragments()

    }


    private fun hideNavigationViewInFragments() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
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
    private fun checkAndRequestContactsPermissions() {
        val readPermission = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.READ_CONTACTS
        )
        val writePermission = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.WRITE_CONTACTS
        )
        val getAccounts = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.GET_ACCOUNTS
        )

        val permissionsToRequest = mutableListOf<String>()

        if (readPermission != PackageManager.PERMISSION_GRANTED) {
            permissionsToRequest.add(Manifest.permission.READ_CONTACTS)
        }
        if (writePermission != PackageManager.PERMISSION_GRANTED) {
            permissionsToRequest.add(Manifest.permission.WRITE_CONTACTS)
        }
        if (getAccounts != PackageManager.PERMISSION_GRANTED) {
            permissionsToRequest.add(Manifest.permission.GET_ACCOUNTS)
        }

        if (permissionsToRequest.isNotEmpty()) {

            requestPermissionLauncher.launch(permissionsToRequest.toTypedArray())
        } else {
            // Разрешения уже были выданы ранее

        }
    }





    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}