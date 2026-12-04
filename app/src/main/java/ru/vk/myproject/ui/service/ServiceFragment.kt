package ru.vk.myproject.ui.service

import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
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
import ru.vk.myproject.service.BoundService
import ru.vk.myproject.service.ForegroundService

@AndroidEntryPoint
class ServiceFragment : Fragment() {
    private var _binding: FragmentServiceBinding? = null
    private val binding get() = _binding!!

    private var boundService:BoundService? = null
    private var isBound = false

    private val connection = object : ServiceConnection{
        override fun onServiceConnected(
            p0: ComponentName?,
            service: IBinder?
        ) {
            val binder = service as BoundService.LocalBinder
            boundService = binder.getService()
            isBound = true
        }

        override fun onServiceDisconnected(p0: ComponentName?) {
            isBound = false
            boundService = null
        }

    }

    private val bgReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == BackgroundService.ACTION_FROM_BG_SERVICE) {
                val message = intent.getStringExtra(BackgroundService.EXTRA_OUTPUT_DATA)
                binding.messageTextView.append(message)
            }
        }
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

        binding.boundServiceButton.setOnClickListener {
            if(isBound){
                val number = boundService?.getRandomNumber()
                val text = boundService?.processText("Переданный текст")
                binding.linearLayout.visibility = View.VISIBLE
                binding.titleServiceTextView.text = text
                binding.messageTextView.text = number.toString()
            }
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

        val intent = Intent(requireContext(), BoundService::class.java)
        requireContext().bindService(intent, connection, Context.BIND_AUTO_CREATE)
    }

    override fun onStop() {
        super.onStop()
        requireContext().unregisterReceiver(bgReceiver)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
        if (isBound) {
            requireContext().unbindService(connection)
            isBound = false
            boundService = null
        }
    }
}