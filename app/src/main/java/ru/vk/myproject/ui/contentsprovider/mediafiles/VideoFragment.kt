package ru.vk.myproject.ui.contentsprovider.mediafiles

import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.MediaController
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentVideoBinding

@AndroidEntryPoint
class VideoFragment : Fragment() {

    private var _binding: FragmentVideoBinding? = null
    private val binding get() = _binding!!

    private val args: VideoFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVideoBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_videoFragment_to_videosFragment)
        }

        if (args.contentUri.toString().isNotEmpty()) {
            setupAndPlayVideo(args.contentUri)
        } else {
            Toast.makeText(
                requireContext(),
                "Ошибка: ссылка на видео не передана",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun setupAndPlayVideo(videoUri: Uri) {
        val mediaController = MediaController(requireContext())
        mediaController.setAnchorView(binding.videoView)

        binding.videoView.apply {
            setMediaController(mediaController)
            setVideoURI(videoUri)

            setOnPreparedListener {
                start()
            }

            setOnErrorListener { _, _, _ ->
                Toast.makeText(
                    requireContext(),
                    "Не удалось воспроизвести видео",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }
        }
    }

    override fun onPause() {
        super.onPause()
        if (binding.videoView.isPlaying) {
            binding.videoView.pause()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.videoView.stopPlayback()
        _binding = null
    }
}