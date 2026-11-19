package ru.vk.myproject.viewmodel.contentsprovider.mediafiles

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.vk.myproject.dto.groupVideosByDate
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.GalleryItemVideo
import ru.vk.myproject.repository.contentsprovider.mediafiles.VideosRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class VideosViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = VideosRepositoryImpl(context)

    private val _galleryItems = MutableStateFlow<List<GalleryItemVideo>>(emptyList())
    val galleryItems: StateFlow<List<GalleryItemVideo>> = _galleryItems.asStateFlow()

    fun loadVideoGallery() {
        viewModelScope.launch {
            val videoItem = repository.getVideos()
            val groupedList = withContext(Dispatchers.Default) {
                groupVideosByDate(videoItem)
            }
            _galleryItems.value = groupedList
        }
    }
}