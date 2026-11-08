package ru.vk.myproject.ui


import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ActivityAppBinding
import ru.vk.myproject.storage.ThemeSharePreferences

@AndroidEntryPoint
class AppActivity : AppCompatActivity() {
    private var _binding: ActivityAppBinding? = null
    private val binding
        get() = _binding
            ?: throw IllegalStateException("Binding for ActivityMainBinding must not be null")
    private lateinit var themePreferences: ThemeSharePreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        themePreferences = ThemeSharePreferences.create(this)
        setTheme(themePreferences.theme)

        super.onCreate(savedInstanceState)
        _binding = ActivityAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        hideNavigationViewInFragments()


    }

    private fun hideNavigationViewInFragments() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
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