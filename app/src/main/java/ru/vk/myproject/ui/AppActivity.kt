package ru.vk.myproject.ui

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.vk.myproject.R
import ru.vk.myproject.databinding.ActivityAppBinding

class AppActivity : AppCompatActivity() {
    private var _binding: ActivityAppBinding? = null
    private val binding
        get() = _binding
            ?: throw IllegalStateException("Binding for ActivityMainBinding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        val sharedPref = getPreferences(Context.MODE_PRIVATE)
        val themeResId = sharedPref.getInt("selected_theme", R.style.AppTheme_Light)

        super.onCreate(savedInstanceState)
        _binding = ActivityAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}