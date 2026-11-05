package ru.vk.myproject.ui


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.vk.myproject.databinding.ActivityAppBinding
import ru.vk.myproject.storage.ThemeSharePreferences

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

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}