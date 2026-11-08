package ru.vk.myproject.ui

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.google.android.material.navigation.NavigationView
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentSettingsBinding
import ru.vk.myproject.viewmodel.SettingsViewModel


@AndroidEntryPoint
class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding
        get() = _binding
            ?: throw IllegalStateException("Binding for FragmentMainBinding must not be null")
    private val viewModel: SettingsViewModel by viewModels()
    private lateinit var navigationView: NavigationView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        navigationView = requireActivity().findViewById(R.id.navigationView)

        themeColorSelection()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_mainFragment)
        }
        binding.lightThemeCheckedTextView.setOnClickListener {
            viewModel.themeColorSelection(R.style.AppTheme_Light)
            activity?.recreate()
        }

        binding.darkThemeCheckedTextView.setOnClickListener {
            viewModel.themeColorSelection(R.style.AppTheme_Dark)
            activity?.recreate()
        }
    }

    private fun hideNavigationView(){
        navigationView = requireActivity().findViewById(R.id.navigationView)
        navigationView.visibility = View.GONE

    }
    private fun themeColorSelection() {
        viewModel.checkTheme.observe(viewLifecycleOwner) {
            if (it == true) {
                binding.lightThemeCheckedTextView.isChecked = true
                binding.darkThemeCheckedTextView.isChecked = false
                binding.lightThemeCheckedTextView.isClickable = false
                binding.darkThemeCheckedTextView.isClickable = true
            } else {
                binding.lightThemeCheckedTextView.isChecked = false
                binding.darkThemeCheckedTextView.isChecked = true
                binding.lightThemeCheckedTextView.isClickable = true
                binding.darkThemeCheckedTextView.isClickable = false

            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}