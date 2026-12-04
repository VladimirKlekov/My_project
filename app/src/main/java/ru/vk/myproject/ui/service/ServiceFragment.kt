package ru.vk.myproject.ui.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentServiceBinding
import ru.vk.myproject.service.BackgroundService
import ru.vk.myproject.service.ForegroundService

@AndroidEntryPoint
class ServiceFragment : Fragment() {
    private var _binding: FragmentServiceBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ViewModel by viewModels()

    private val bgReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == BackgroundService.ACTION_FROM_BG_SERVICE) {
                val message = intent.getStringExtra(BackgroundService.EXTRA_OUTPUT_DATA)
                binding.messageTextView.append(message)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentServiceBinding.inflate(inflater, container, false)
        binding.linearLayout.visibility = View.GONE

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_serviceFragment_to_mainFragment)
        }

        binding.backgroundServiceButton.setOnClickListener {
            binding.linearLayout.visibility = View.VISIBLE
            sendDataToService()
        }

        binding.foregroundServiceButton.setOnClickListener {
            val intent = Intent(requireContext(), ForegroundService::class.java)
            ContextCompat.startForegroundService(requireContext(), intent)
            Toast.makeText(requireContext(), "Foreground Service работает", Toast.LENGTH_SHORT).show()
        }
    }

    private fun sendDataToService() {
        val intent = Intent(requireContext(), BackgroundService::class.java).apply {
            putExtra(BackgroundService.EXTRA_INPUT_DATA, "API")
        }
        requireContext().startService(intent)
    }

    override fun onStart() {
        super.onStart()
        val bgFilter = IntentFilter(BackgroundService.ACTION_FROM_BG_SERVICE)
        ContextCompat.registerReceiver(
            requireContext(),
            bgReceiver,
            bgFilter,
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onStop() {
        super.onStop()
        requireContext().unregisterReceiver(bgReceiver)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}