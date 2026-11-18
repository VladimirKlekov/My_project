package ru.vk.myproject.ui.contentsprovider.alarm

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentAlarmBinding
import java.util.Locale


class AlarmFragment : Fragment() {
    private var _binding: FragmentAlarmBinding? = null
    private val binding get() = _binding!!

    private lateinit var settingAlarm: SettingAlarm


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAlarmBinding.inflate(inflater, container, false)
        settingAlarm = SettingAlarm(requireContext())

        binding.timePicker.is24HourView
        binding.timePicker.setOnTimeChangedListener { _, selectedHour, selectedMinute ->
            val formattedTime = String.format(Locale.US, "%02d:%02d", selectedHour, selectedMinute)
        }


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.setAlarmButton.setOnClickListener {
            settingAlarm.installingAlarm(
                hour = binding.timePicker.hour,
                minute = binding.timePicker.minute
            )
        }
        binding.cancelAlarmButton.setOnClickListener {
            findNavController().navigate(R.id.action_alarmFragment_to_contentProviderMenuFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}