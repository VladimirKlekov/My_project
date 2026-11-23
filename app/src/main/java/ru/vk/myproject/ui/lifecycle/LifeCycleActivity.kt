package ru.vk.myproject.ui.lifecycle

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.vk.myproject.databinding.ActivityLifeCycleBinding
import ru.vk.myproject.ui.AppActivity
import kotlin.time.measureTime

class LifeCycleActivity : AppCompatActivity() {

    private var _binding: ActivityLifeCycleBinding? = null
    private val binding
        get() = _binding!!
    private val listDownloadActivity = arrayListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        _binding = ActivityLifeCycleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val name = "LifeCycleActivity"
        binding.nameActivityTextView.text = name
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onCreate Activity -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadActivity.add(time)
        binding.descriptionTextView.text = listDownloadActivity.joinToString(separator = "\n")

        binding.exitButton.setOnClickListener {
            val intent = Intent(this, AppActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onStart Activity -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadActivity.add(time)
        binding.descriptionTextView.text = listDownloadActivity.joinToString(separator = "\n")
    }

    override fun onResume() {
        super.onResume()
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onResume Activity -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadActivity.add(time)
        binding.descriptionTextView.text = listDownloadActivity.joinToString(separator = "\n")
    }

    override fun onPause() {
        super.onPause()

        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onPause() Activity -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadActivity.add(time)
        binding.descriptionTextView.text = listDownloadActivity.joinToString(separator = "\n")
    }

    override fun onStop() {
        super.onStop()

        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onStop() Activity -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadActivity.add(time)
        binding.descriptionTextView.text = listDownloadActivity.joinToString(separator = "\n")
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}