package ru.vk.myproject.ui.coroutines

import androidx.fragment.app.viewModels
import android.os.Bundle
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentCoroutinesBinding
import ru.vk.myproject.dto.UserUiState
import ru.vk.myproject.viewmodel.coroutines.CoroutinesViewModel
import kotlin.time.Duration.Companion.milliseconds


@AndroidEntryPoint
class CoroutinesFragment : Fragment() {
    private var _binding: FragmentCoroutinesBinding? = null
    private val binding get() = _binding!!
    private var job: Job? = null
    private val viewModel: CoroutinesViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCoroutinesBinding.inflate(inflater, container, false)


        if (Looper.myLooper() == Looper.getMainLooper()) {
            val colorGreen = ContextCompat.getColor(requireContext(), R.color.bright_green)
            binding.mainFlowTextView.setTextColor(colorGreen)
        }
        getUserDispatchers()

        val listFunctions = listOf(
            ::getUserDispatchersIO,
            ::getUserDispatchersDefault,
            ::getUserDispatchersUnconfined
        )

        job = viewLifecycleOwner.lifecycleScope.launch {
            val whiteGreen =
                ContextCompat.getColor(requireContext(), R.color.white)
            binding.dispatchersFlowTextView.setTextColor(whiteGreen)
            for (element in listFunctions) {

                delay(5000.milliseconds)
                binding.userNameTextView.text = ""
                binding.durationFlowTextView.text = ""
                element()
            }
            job?.cancel()
            job = viewLifecycleOwner.lifecycleScope.launch(Dispatchers.Unconfined) {}
            job?.cancel()
            job = null
            Toast.makeText(requireContext(), "Тестирование завершено", Toast.LENGTH_SHORT).show()
        }


        return binding.root
    }

    private fun getUserDispatchersIO() {
        viewModel.getUserDispatchersIO(1)
    }

    private fun getUserDispatchersDefault() {
        viewModel.getUserDispatchersDefault(2)
    }

    private fun getUserDispatchersUnconfined() {
        viewModel.getUserDispatchersUnconfined(3)
    }

    private fun getUserDispatchers() {
        viewLifecycleOwner.lifecycleScope.launch {
            // repeatOnLifecycle безопасно останавливает сбор при сворачивании приложения
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    when (state) {
                        is UserUiState.Success -> {
                            val colorRed = ContextCompat.getColor(requireContext(), R.color.red)
                            binding.dispatchersFlowTextView.setTextColor(colorRed)
                            binding.userNameTextView.text = state.user.name
                            binding.durationFlowTextView.text = state.user.duration
                        }

                        is UserUiState.Error -> {}
                        UserUiState.Loading -> {
                            val colorGreen =
                                ContextCompat.getColor(requireContext(), R.color.bright_green)
                            binding.dispatchersFlowTextView.setTextColor(colorGreen)
                        }
                    }


                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        job?.cancel()
        job = null
        _binding = null
    }
}