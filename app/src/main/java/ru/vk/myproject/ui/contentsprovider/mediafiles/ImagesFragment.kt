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
import ru.vk.myproject.adapter.GalleryAdapter
import ru.vk.myproject.databinding.FragmentImagesBinding
import ru.vk.myproject.viewmodel.contentsprovider.mediafiles.ImagesViewModel

@AndroidEntryPoint
class ImagesFragment : Fragment() {
    private var _binding: FragmentImagesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ImagesViewModel by viewModels()
    private lateinit var galleryAdapter: GalleryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentImagesBinding.inflate(inflater, container, false)

        FastScrollerBuilder(binding.imagesRecyclerView)
            .useMd2Style()
            .build()


        galleryAdapter = GalleryAdapter { photoItem ->
            findNavController().navigate(
                ImagesFragmentDirections.actionImagesFragmentToImageFragment(
                    photoItem.dateTakenMillis,
                    photoItem.uri
                )
            )
        }

        setupRecyclerView()
        viewModel.loadGallery()
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.galleryItems.collect { groupedItems ->
                    galleryAdapter.submitList(groupedItems)
                }
            }
        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_imagesFragment_to_mediaFilesFragment)
        }
    }

    private fun setupRecyclerView() {
        val columnsCount = 3 // Количество фото в одном ряду

        val gridLayoutManager = GridLayoutManager(requireContext(), columnsCount).apply {
            spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                override fun getSpanSize(position: Int): Int {
                    return when (galleryAdapter.getItemViewType(position)) {
                        GalleryAdapter.TYPE_HEADER -> columnsCount // Заголовок занимает все 3 колонки
                        GalleryAdapter.TYPE_PHOTO -> 1             // Фотография занимает 1 колонку
                        else -> 1
                    }
                }
            }
            // Кэширую индексы для плавной прокрутки
            spanSizeLookup.isSpanIndexCacheEnabled = true
        }

        binding.imagesRecyclerView.apply {
            layoutManager = gridLayoutManager
            adapter = galleryAdapter
            setHasFixedSize(true)
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}