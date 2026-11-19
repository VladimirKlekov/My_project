package ru.vk.myproject.ui.contentsprovider.mediafiles

import android.net.Uri
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import dagger.hilt.android.AndroidEntryPoint
import androidx.media3.common.MediaItem
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import ru.vk.myproject.R
import ru.vk.myproject.adapter.AudioAdapter
import ru.vk.myproject.databinding.FragmentAudioBinding
import ru.vk.myproject.viewmodel.contentsprovider.mediafiles.AudioViewModel

@AndroidEntryPoint
class AudioFragment : Fragment() {
    private var _binding: FragmentAudioBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AudioViewModel by viewModels()
    private var player: ExoPlayer? = null
    private var currentPlayingUri: Uri? = null
    private lateinit var audioAdapter: AudioAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAudioBinding.inflate(inflater, container, false)

        binding.playPauseButton.setIconResource(R.drawable.ic_stop_24)

        FastScrollerBuilder(binding.contactsRecyclerView)
            .useMd2Style()
            .build()
        audioAdapter = AudioAdapter(onAudioClick = ::playOrPauseAudio)
        binding.contactsRecyclerView.adapter = audioAdapter
        viewLifecycleOwner.lifecycleScope.launch {
            audioAdapter.submitList(viewModel.getAudioFiles())

        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        player = ExoPlayer.Builder(requireContext()).build()

        player?.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                updateButtonIcon(isPlaying)
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    currentPlayingUri = null
                }
            }
        })

        binding.playPauseButton.setOnClickListener {
            val player = player ?: return@setOnClickListener
            if (player.isPlaying) {
                player.pause()
            } else {
                player.play()
            }
        }

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_audioFragment_to_mediaFilesFragment)
        }
    }

    private fun updateButtonIcon(isPlaying: Boolean) {
        val iconRes = if (isPlaying) {
            android.R.drawable.ic_media_pause
        } else {
            android.R.drawable.ic_media_play
        }
        binding.playPauseButton.setIconResource(iconRes)
    }

    private fun playOrPauseAudio(uri: Uri) {
        val exoPlayer = player ?: return

        if (currentPlayingUri == uri) {
            if (exoPlayer.isPlaying) {
                exoPlayer.pause()
            } else {
                exoPlayer.play()

            }
        } else {
            currentPlayingUri = uri
            val mediaItem = MediaItem.fromUri(uri)
            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.prepare()
            exoPlayer.play()
        }
    }

    override fun onStop() {
        super.onStop()
        player?.pause()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        player?.release()
        player = null
    }
}