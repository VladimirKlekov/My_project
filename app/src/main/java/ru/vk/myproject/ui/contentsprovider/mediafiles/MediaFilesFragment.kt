package ru.vk.myproject.ui.contentsprovider.mediafiles

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentMediaFilesBinding


@AndroidEntryPoint
class MediaFilesFragment : Fragment() {
    private var _binding: FragmentMediaFilesBinding? =null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMediaFilesBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imagesButton.setOnClickListener {
            findNavController().navigate(R.id.action_mediaFilesFragment_to_imagesFragment)
        }

        binding.videoButton.setOnClickListener {
            findNavController().navigate(R.id.action_mediaFilesFragment_to_videosFragment)
        }
        binding.audioButton.setOnClickListener {
            findNavController().navigate(R.id.action_mediaFilesFragment_to_audioFragment)
        }

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_mediaFilesFragment_to_contentProviderMenuFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
    }
