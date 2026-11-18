package ru.vk.myproject.ui.contentsprovider.mediafiles

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import ru.vk.myproject.R
import ru.vk.myproject.adapter.VideoAdapter
import ru.vk.myproject.databinding.FragmentVideosBinding
import ru.vk.myproject.viewmodel.contentsprovider.mediafiles.VideosViewModel

@AndroidEntryPoint
class VideosFragment : Fragment() {
    private var _binding: FragmentVideosBinding? = null
    private val binging get() = _binding!!


    private val viewModel: VideosViewModel by viewModels()
    private lateinit var videoAdapter: VideoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVideosBinding.inflate(inflater, container, false)

        FastScrollerBuilder(binging.videoRecyclerView)
            .useMd2Style()
            .build()

        videoAdapter = VideoAdapter { videoItem ->
            findNavController().navigate(
                VideosFragmentDirections.actionVideosFragmentToVideoFragment(
                    videoItem.uri
                )
            )
        }

        setupRecyclerView()
        viewModel.loadVideoGallery()
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.galleryItems.collect { groupedItems ->
                    videoAdapter.submitList(groupedItems)
                }
            }
        }

        return binging.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binging.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_videosFragment_to_mediaFilesFragment)
        }
    }

    private fun setupRecyclerView() {
        val columnsCount = 3 // Количество фото в одном ряду

        val gridLayoutManager = GridLayoutManager(requireContext(), columnsCount).apply {
            spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                override fun getSpanSize(position: Int): Int {
                    return when (videoAdapter.getItemViewType(position)) {
                        VideoAdapter.TYPE_HEADER_FOR_VIDEO -> columnsCount // Заголовок занимает все 3 колонки
                        VideoAdapter.TYPE_VIDEO -> 1             // Фотография занимает 1 колонку
                        else -> 1
                    }
                }
            }
            spanSizeLookup.isSpanIndexCacheEnabled = true
        }

        binging.videoRecyclerView.apply {
            layoutManager = gridLayoutManager
            adapter = videoAdapter
            setHasFixedSize(true)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}