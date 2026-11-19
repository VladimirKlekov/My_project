package ru.vk.myproject.ui.contentsprovider

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentContentProviderMenuBinding

@AndroidEntryPoint
class ContentProviderMenuFragment : Fragment() {
    private var _binding: FragmentContentProviderMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContentProviderMenuBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_contentProviderMenuFragment_to_mainFragment)
        }

        binding.contactsButton.setOnClickListener {
            findNavController().navigate(R.id.action_contentProviderMenuFragment_to_contactsFragment)
        }

        binding.mediaStoreButton.setOnClickListener {
            findNavController().navigate(R.id.action_contentProviderMenuFragment_to_mediaFilesFragment)
        }

        binding.calendarButton.setOnClickListener {
            findNavController().navigate(R.id.action_contentProviderMenuFragment_to_calendarFragment)
        }
        binding.alarmClockButton.setOnClickListener {
            findNavController().navigate(R.id.action_contentProviderMenuFragment_to_alarmFragment)
        }
        binding.fileProviderButton.setOnClickListener {
            findNavController().navigate(R.id.action_contentProviderMenuFragment_to_downloadFileFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}