package ru.vk.myproject.ui.koin

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.android.ext.android.inject
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentKoinBinding


class KoinFragment : Fragment() {
    private var _binding: FragmentKoinBinding? = null
    private val binding get() = _binding!!

    /**koin**/
    private val koinViewModel: KoinViewModel by viewModel()

    //вызов на прямую
    private val koinRepository: KoinRepository by inject()
    private val koinService: KoinService by inject()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKoinBinding.inflate(inflater, container, false)

        val koinService = "Текст из KoinService: ${koinService.text()}"
        binding.koinServiceTextView.text = koinService
        val koinRepository = "Текст из KoinRepository: ${koinRepository.getText()}"
        binding.koinRepositoryTextView.text = koinRepository
        val koinViewModel = "Текст из KoinViewModel: ${koinViewModel.newText}"
        binding.koinViewModelTextView.text = koinViewModel


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_koinFragment_to_mainFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}