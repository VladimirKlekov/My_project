package ru.vk.myproject.ui.broadcastreceive.usb

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ru.vk.myproject.classes.BatteryMonitor
import ru.vk.myproject.databinding.FragmentBRUsbBinding
import ru.vk.myproject.dto.BatteryState


class BRUsbFragment : Fragment() {
    private var _binding: FragmentBRUsbBinding? = null
    private val binding get() = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBRUsbBinding.inflate(inflater, container, false)

        val batteryMonitor = BatteryMonitor(requireContext()) { state ->
            updateUI(state)
        }
        viewLifecycleOwner.lifecycle.addObserver(batteryMonitor)

        return binding.root
    }

    private fun updateUI(state: BatteryState) {
        binding.progressBarBattery?.progress = state.percentage
        val batteryPct:String = "${state.percentage}%"
        binding.percentageTextView.text = batteryPct

        binding.statusTextView?.text = when {
            state.isCharging && state.isUsbCharge -> "Заряжается от USB"
            state.isCharging && state.isAcCharge -> "Заряжается от сети"
            state.isCharging -> "Заряжается"
            else -> "Не заряжается"
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}